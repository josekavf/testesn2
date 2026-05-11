import { useEffect, useState } from "react";
import { Plus, Pencil, Trash2, Loader2, ShieldCheck } from "lucide-react";
import { useForm } from "react-hook-form";
import { zodResolver } from "@hookform/resolvers/zod";
import * as z from "zod";
import { toast } from "sonner";
import api from "@/api/api";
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

interface Usuario {
  id?: number;
  login: string;
  senha?: string;
}

const usuarioSchema = z.object({
  login: z.string().min(3, "Login deve ter no mínimo 3 caracteres"),
  senha: z.string().min(6, "Senha deve ter no mínimo 6 caracteres").optional().or(z.literal("")),
});

type UsuarioFormData = z.infer<typeof usuarioSchema>;

export default function Usuarios() {
  const [usuarios, setUsuarios] = useState<Usuario[]>([]);
  const [isLoading, setIsLoading] = useState(true);
  const [isModalOpen, setIsModalOpen] = useState(false);
  const [editingUsuario, setEditingUsuario] = useState<Usuario | null>(null);

  const {
    register,
    handleSubmit,
    reset,
    formState: { errors, isSubmitting },
  } = useForm<UsuarioFormData>({
    resolver: zodResolver(usuarioSchema),
  });

  const fetchUsuarios = async () => {
    try {
      const response = await api.get("/usuarios");
      setUsuarios(response.data);
    } catch (error) {
      toast.error("Erro ao carregar usuários");
    } finally {
      setIsLoading(false);
    }
  };

  useEffect(() => {
    fetchUsuarios();
  }, []);

  useEffect(() => {
    if (editingUsuario) {
      reset({ login: editingUsuario.login, senha: "" });
    } else {
      reset({ login: "", senha: "" });
    }
  }, [editingUsuario, reset]);

  const onSubmit = async (data: UsuarioFormData) => {
    try {
      if (editingUsuario) {
        await api.put(`/usuarios/${editingUsuario.id}`, data);
        toast.success("Usuário atualizado com sucesso!");
      } else {
        await api.post("/auth/register", data);
        toast.success("Usuário cadastrado com sucesso!");
      }
      setIsModalOpen(false);
      setEditingUsuario(null);
      fetchUsuarios();
    } catch (error) {
      toast.error("Erro ao salvar usuário");
    }
  };

  const handleDelete = async (id: number) => {
    if (confirm("Deseja realmente excluir este usuário?")) {
      try {
        await api.delete(`/usuarios/${id}`);
        toast.success("Usuário excluído!");
        fetchUsuarios();
      } catch (error) {
        toast.error("Erro ao excluir usuário");
      }
    }
  };

  return (
    <div className="space-y-6">
      <div className="flex justify-between items-center">
        <h1 className="text-3xl font-bold text-slate-900 flex items-center gap-3">
          <ShieldCheck className="text-blue-600" /> Usuários
        </h1>
        <Dialog open={isModalOpen} onOpenChange={(open: boolean) => {
          setIsModalOpen(open);
          if (!open) setEditingUsuario(null);
        }}>
          <DialogTrigger render={<Button className="flex items-center gap-2" />}>
            <Plus size={20} /> Novo Usuário
          </DialogTrigger>
          <DialogContent>
            <DialogHeader>
              <DialogTitle>
                {editingUsuario ? "Editar Usuário" : "Novo Usuário"}
              </DialogTitle>
            </DialogHeader>
            <form onSubmit={handleSubmit(onSubmit)} className="space-y-4 py-4">
              <div className="space-y-2">
                <Label htmlFor="login">Login</Label>
                <Input id="login" {...register("login")} />
                {errors.login && <p className="text-sm text-red-500">{errors.login.message}</p>}
              </div>
              <div className="space-y-2">
                <Label htmlFor="senha">Senha {editingUsuario && "(deixe em branco para não alterar)"}</Label>
                <Input id="senha" type="password" {...register("senha")} />
                {errors.senha && <p className="text-sm text-red-500">{errors.senha.message}</p>}
              </div>
              <Button type="submit" className="w-full" disabled={isSubmitting}>
                {isSubmitting ? <Loader2 className="animate-spin" /> : "Salvar"}
              </Button>
            </form>
          </DialogContent>
        </Dialog>
      </div>

      <div className="bg-white rounded-lg border shadow-sm max-w-2xl">
        <Table>
          <TableHeader>
            <TableRow>
              <TableHead>Login</TableHead>
              <TableHead className="text-right">Ações</TableHead>
            </TableRow>
          </TableHeader>
          <TableBody>
            {isLoading ? (
              <TableRow>
                <TableCell colSpan={2} className="text-center py-8 text-slate-500">
                  Carregando usuários...
                </TableCell>
              </TableRow>
            ) : usuarios.length === 0 ? (
              <TableRow>
                <TableCell colSpan={2} className="text-center py-8 text-slate-500">
                  Nenhum usuário cadastrado.
                </TableCell>
              </TableRow>
            ) : (
              usuarios.map((usuario) => (
                <TableRow key={usuario.id}>
                  <TableCell className="font-medium">{usuario.login}</TableCell>
                  <TableCell className="text-right space-x-2">
                    <Button
                      variant="ghost"
                      size="icon"
                      onClick={() => {
                        setEditingUsuario(usuario);
                        setIsModalOpen(true);
                      }}
                    >
                      <Pencil size={18} className="text-blue-600" />
                    </Button>
                    <Button
                      variant="ghost"
                      size="icon"
                      onClick={() => usuario.id && handleDelete(usuario.id)}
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
