import { useEffect, useState } from "react";
import { Plus, Pencil, Trash2, Loader2, Package } from "lucide-react";
import { useForm } from "react-hook-form";
import { zodResolver } from "@hookform/resolvers/zod";
import * as z from "zod";
import { toast } from "sonner";
import api from "@/api/api";
import type { Produto } from "@/types/produto";
import { Button } from "@/components/ui/button";
import {
  Table,
  TableBody,
  TableCell,
  TableHead,
  TableHeader,
  TableRow,
} from "@/components/ui/table";
import {
  Dialog,
  DialogContent,
  DialogHeader,
  DialogTitle,
  DialogTrigger,
} from "@/components/ui/dialog";
import { Input } from "@/components/ui/input";
import { Label } from "@/components/ui/label";

const produtoSchema = z.object({
  nome: z.string().min(2, "Nome deve ter no mínimo 2 caracteres"),
  preco: z.number().min(0.01, "Preço deve ser maior que zero"),
  categoria: z.string().optional(),
  quantidadeEstoque: z.number().int().min(0, "Estoque não pode ser negativo"),
});

type ProdutoFormData = z.infer<typeof produtoSchema>;

export default function Produtos() {
  const [produtos, setProdutos] = useState<Produto[]>([]);
  const [isLoading, setIsLoading] = useState(true);
  const [isModalOpen, setIsModalOpen] = useState(false);
  const [editingProduto, setEditingProduto] = useState<Produto | null>(null);

  const {
    register,
    handleSubmit,
    reset,
    formState: { errors, isSubmitting },
  } = useForm<ProdutoFormData>({
    resolver: zodResolver(produtoSchema),
  });

  const fetchProdutos = async () => {
    try {
      const response = await api.get("/produtos");
      setProdutos(response.data);
    } catch (error) {
      toast.error("Erro ao carregar produtos");
    } finally {
      setIsLoading(false);
    }
  };

  useEffect(() => {
    fetchProdutos();
  }, []);

  useEffect(() => {
    if (editingProduto) {
      reset({
        nome: editingProduto.nome,
        preco: editingProduto.preco,
        categoria: editingProduto.categoria || "",
        quantidadeEstoque: editingProduto.quantidadeEstoque,
      });
    } else {
      reset({ nome: "", preco: 0, categoria: "", quantidadeEstoque: 0 });
    }
  }, [editingProduto, reset]);

  const onSubmit = async (data: ProdutoFormData) => {
    try {
      if (editingProduto) {
        await api.put(`/produtos/${editingProduto.id}`, data);
        toast.success("Produto atualizado com sucesso!");
      } else {
        await api.post("/produtos", data);
        toast.success("Produto cadastrado com sucesso!");
      }
      setIsModalOpen(false);
      setEditingProduto(null);
      fetchProdutos();
    } catch (error) {
      toast.error("Erro ao salvar produto");
    }
  };

  const handleDelete = async (id: number) => {
    if (confirm("Deseja realmente excluir este produto?")) {
      try {
        await api.delete(`/produtos/${id}`);
        toast.success("Produto excluído!");
        fetchProdutos();
      } catch (error) {
        toast.error("Erro ao excluir produto");
      }
    }
  };

  return (
    <div className="space-y-6">
      <div className="flex justify-between items-center">
        <h1 className="text-3xl font-bold text-slate-900 flex items-center gap-3">
          <Package className="text-blue-600" /> Produtos
        </h1>
        <Dialog open={isModalOpen} onOpenChange={(open: boolean) => {
          setIsModalOpen(open);
          if (!open) setEditingProduto(null);
        }}>
          <DialogTrigger render={<Button className="flex items-center gap-2" />}>
            <Plus size={20} /> Novo Produto
          </DialogTrigger>
          <DialogContent>
            <DialogHeader>
              <DialogTitle>
                {editingProduto ? "Editar Produto" : "Novo Produto"}
              </DialogTitle>
            </DialogHeader>
            <form onSubmit={handleSubmit(onSubmit)} className="space-y-4 py-4">
              <div className="space-y-2">
                <Label htmlFor="nome">Nome</Label>
                <Input id="nome" {...register("nome")} />
                {errors.nome && <p className="text-sm text-red-500">{errors.nome.message}</p>}
              </div>
              <div className="grid grid-cols-2 gap-4">
                <div className="space-y-2">
                  <Label htmlFor="preco">Preço (R$)</Label>
                  <Input id="preco" type="number" step="0.01" {...register("preco", { valueAsNumber: true })} />
                  {errors.preco && <p className="text-sm text-red-500">{errors.preco.message}</p>}
                </div>
                <div className="space-y-2">
                  <Label htmlFor="estoque">Estoque</Label>
                  <Input id="estoque" type="number" {...register("quantidadeEstoque", { valueAsNumber: true })} />
                  {errors.quantidadeEstoque && <p className="text-sm text-red-500">{errors.quantidadeEstoque.message}</p>}
                </div>
              </div>
              <div className="space-y-2">
                <Label htmlFor="categoria">Categoria</Label>
                <Input id="categoria" {...register("categoria")} />
              </div>
              <Button type="submit" className="w-full" disabled={isSubmitting}>
                {isSubmitting ? <Loader2 className="animate-spin" /> : "Salvar"}
              </Button>
            </form>
          </DialogContent>
        </Dialog>
      </div>

      <div className="bg-white rounded-lg border shadow-sm">
        <Table>
          <TableHeader>
            <TableRow>
              <TableHead>Nome</TableHead>
              <TableHead>Categoria</TableHead>
              <TableHead>Preço</TableHead>
              <TableHead>Estoque</TableHead>
              <TableHead className="text-right">Ações</TableHead>
            </TableRow>
          </TableHeader>
          <TableBody>
            {isLoading ? (
              <TableRow>
                <TableCell colSpan={5} className="text-center py-8 text-slate-500">
                  Carregando produtos...
                </TableCell>
              </TableRow>
            ) : produtos.length === 0 ? (
              <TableRow>
                <TableCell colSpan={5} className="text-center py-8 text-slate-500">
                  Nenhum produto cadastrado.
                </TableCell>
              </TableRow>
            ) : (
              produtos.map((produto) => (
                <TableRow key={produto.id}>
                  <TableCell className="font-medium">{produto.nome}</TableCell>
                  <TableCell>{produto.categoria || "-"}</TableCell>
                  <TableCell>
                    {new Intl.NumberFormat("pt-BR", {
                      style: "currency",
                      currency: "BRL",
                    }).format(produto.preco)}
                  </TableCell>
                  <TableCell>{produto.quantidadeEstoque}</TableCell>
                  <TableCell className="text-right space-x-2">
                    <Button
                      variant="ghost"
                      size="icon"
                      onClick={() => {
                        setEditingProduto(produto);
                        setIsModalOpen(true);
                      }}
                    >
                      <Pencil size={18} className="text-blue-600" />
                    </Button>
                    <Button
                      variant="ghost"
                      size="icon"
                      onClick={() => produto.id && handleDelete(produto.id)}
                    >
                      <Trash2 size={18} className="text-red-600" />
                    </Button>
                  </TableCell>
                </TableRow>
              ))
            )}
          </TableBody>
        </Table>
      </div>
    </div>
  );
}
