import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../../environments/environment';
import { CreateProductRequest, Product, ProductStats, UpdateProductRequest } from '../models/product.model';

@Injectable({ providedIn: 'root' })
export class ProductService {
  private http = inject(HttpClient);
  private base = `${environment.apiUrl}/api/products`;

  getAll()                                    { return this.http.get<Product[]>(this.base); }
  getById(id: number)                         { return this.http.get<Product>(`${this.base}/${id}`); }
  create(body: CreateProductRequest)          { return this.http.post<Product>(this.base, body); }
  update(id: number, b: UpdateProductRequest) { return this.http.put<Product>(`${this.base}/${id}`, b); }
  delete(id: number)                          { return this.http.delete<void>(`${this.base}/${id}`); }
  getStats()                                  { return this.http.get<ProductStats>(`${this.base}/stats`); }
  search(q: string)                           { return this.http.get<Product[]>(`${this.base}/search`, { params: { q } }); }
}
