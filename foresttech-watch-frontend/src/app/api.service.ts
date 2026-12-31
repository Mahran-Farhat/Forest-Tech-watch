import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Article, DashboardStats, FeedSource, Page } from './models';

@Injectable({ providedIn: 'root' })
export class ApiService {
  private http = inject(HttpClient);
  private base = 'http://localhost:8080/foresttech-watch/api';

  articles(filters: { keyword?: string; category?: string; source?: string; page?: number; size?: number }) {
    let params = new HttpParams()
      .set('page', filters.page ?? 0)
      .set('size', filters.size ?? 9);
    if (filters.keyword) params = params.set('keyword', filters.keyword);
    if (filters.category) params = params.set('category', filters.category);
    if (filters.source) params = params.set('source', filters.source);
    return this.http.get<Page<Article>>(`${this.base}/articles`, { params });
  }
  article(id: number) { return this.http.get<Article>(`${this.base}/articles/${id}`); }
  categories() { return this.http.get<string[]>(`${this.base}/articles/meta/categories`); }
  sources() { return this.http.get<FeedSource[]>(`${this.base}/sources`); }
  stats() { return this.http.get<DashboardStats>(`${this.base}/dashboard/stats`); }
  collect() { return this.http.post<{message: string; importedArticles: number}>(`${this.base}/ingestion/run`, {}); }
}
