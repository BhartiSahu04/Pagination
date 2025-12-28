import {Component} from '@angular/core';
import {RouterOutlet} from '@angular/router';
import {FormsModule} from "@angular/forms";
import {ProductService} from "./services/product.service";
import {Product} from "./model/product.model";
import {NgClass, NgForOf, NgIf} from "@angular/common";

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [
    FormsModule,
    NgForOf,
    NgIf
  ],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent {
  title = 'demo';

  products: Product[] = [];

  product: Product = {
    id: 0,
    name: '',
    price: 0,
    quantity: 0
  };


  searchName: string;
minPrice: number;
maxPrice: number;
minQty: number;
maxQty: number;



  message:String;

  offset = 0;
  pageSize = 6;
  sortField = 'name';

  totalRecords = 0;

  constructor(private productService: ProductService) {
  }

  ngOnInit(): void {
    this.loadAll();
  }

  loadAll() {
    this.productService.getAll().subscribe(res => {
      this.products = res.response;
      this.totalRecords = res.recordCount;
    });
  }

  sortBy(field: string) {
    this.productService.getSorted(field).subscribe(res => {
      this.products = res.response;
    });
  }

  paginate() {
    this.productService.getPaginated(this.offset, this.pageSize)
      .subscribe(res => {
        this.products = res.response.content;
        this.totalRecords = res.response.totalElements;
      });
  }

  paginateAndSort() {
    this.productService
      .getPaginatedAndSorted(this.offset, this.pageSize, this.sortField)
      .subscribe(res => {
        this.products = res.response.content;
        this.totalRecords = res.response.totalElements;
      });
  }

  nextPage() {
    this.offset++;
    this.paginateAndSort();
  }

  prevPage() {
    if (this.offset > 0) {
      this.offset--;
      this.paginateAndSort();
    }
  }

  createProduct() {
    this.productService.create(this.product).subscribe({
      next:(res)=>{
        this.message=res.response;
        this.loadAll();
      }
    });
  }


applyFilter() {
  this.productService
      .filterProducts(this.searchName, this.minPrice, this.maxPrice, this.minQty, this.maxQty)
      .subscribe(res => {
          this.products = res.response;
          this.totalRecords = res.recordCount;
      });
}





}
