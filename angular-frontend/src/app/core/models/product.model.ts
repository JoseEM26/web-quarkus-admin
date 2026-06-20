export interface Product {
  id: number;
  name: string;
  description: string;
  price: number;
  quantity: number;
  inStock: boolean;
  createdBy: string;
  createdAt: string;
  updatedAt: string;
}

export interface CreateProductRequest {
  name: string;
  description: string;
  price: number;
  quantity: number;
}

export interface UpdateProductRequest extends CreateProductRequest {}

export interface ProductStats {
  total: number;
  inStock: number;
  outOfStock: number;
  totalValue: number;
  averagePrice: number;
}
