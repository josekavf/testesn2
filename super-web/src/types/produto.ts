export interface Produto {
  id?: number;
  nome: string;
  preco: number;
  categoria?: string;
  dataValidade?: string;
  quantidadeEstoque: number;
}
