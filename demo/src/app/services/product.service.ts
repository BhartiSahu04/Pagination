import {Injectable} from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';

import {Observable} from "rxjs";
import {ApiResponse} from "../model/api-response.model";
import {Product} from "../model/product.model";

@Injectable({
  providedIn: 'root'
})
export class ProductService {

  private baseUrl = 'http://localhost:8084/products';

  constructor(private http: HttpClient) {
  }


  create(product: Product): Observable<ApiResponse<String>> {
    return this.http.post<ApiResponse<String>>(`${this.baseUrl}/create`, product)
  }

  // GET ALL
  getAll(): Observable<ApiResponse<Product[]>> {
    return this.http.get<ApiResponse<Product[]>>(`${this.baseUrl}/get`);
  }

  // SORT
  getSorted(field: string): Observable<ApiResponse<Product[]>> {
    return this.http.get<ApiResponse<Product[]>>(`${this.baseUrl}/${field}`);
  }

  // PAGINATION
  getPaginated(offset: number, pageSize: number): Observable<ApiResponse<any>> {
    return this.http.get<ApiResponse<any>>(
      `${this.baseUrl}/pagination/${offset}/${pageSize}`
    );
  }

  // PAGINATION + SORT
  getPaginatedAndSorted(
    offset: number,
    pageSize: number,
    field: string
  ): Observable<ApiResponse<any>> {
    return this.http.get<ApiResponse<any>>(
      `${this.baseUrl}/paginationAndSort/${offset}/${pageSize}/${field}`
    );
  }

 // product.service.ts

 filterProducts(
  name?: string,
  minPrice?: number,
  maxPrice?: number,
  minQty?: number,
  maxQty?: number
): Observable<{ recordCount: number, response: Product[] }> {

  let params = new HttpParams();
  if (name)      params = params.set('name', name);
  if (minPrice)  params = params.set('minPrice', minPrice);
  if (maxPrice)  params = params.set('maxPrice', maxPrice);
  if (minQty)    params = params.set('minQty', minQty);
  if (maxQty)    params = params.set('maxQty', maxQty);

  return this.http.get<{ recordCount: number, response: Product[] }>(
    `${this.baseUrl}/filter`,
    { params }
  );
}



}
