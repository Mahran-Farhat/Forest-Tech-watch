import { Component, OnInit, inject } from '@angular/core';
import { CommonModule, DatePipe } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService } from './api.service';
import { Article, DashboardStats, FeedSource, Page } from './models';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, FormsModule, DatePipe],
  templateUrl: './app.component.html'
})
export class AppComponent implements OnInit {
  private api = inject(ApiService);
  page: 'dashboard' | 'articles' | 'sources' = 'dashboard';
  stats?: DashboardStats;
  articlesPage?: Page<Article>;
  sources: FeedSource[] = [];
  selectedArticle?: Article;
  categories: string[] = [];
  keyword = '';
  category = '';
  source = '';
  currentPage = 0;
  loading = false;
  error = '';
  notice = '';

  ngOnInit() {
    this.loadDashboard();
    this.loadArticles();
    this.api.categories().subscribe({ next: x => this.categories = x, error: () => {} });
    this.api.sources().subscribe({ next: x => this.sources = x, error: () => {} });
  }

  loadDashboard() {
    this.api.stats().subscribe({
      next: data => this.stats = data,
      error: () => this.error = 'Cannot load dashboard. Is the Spring Boot backend running?'
    });
  }

  loadArticles() {
    this.loading = true;
    this.error = '';
    this.api.articles({ keyword: this.keyword, category: this.category, source: this.source, page: this.currentPage })
      .subscribe({
        next: data => { this.articlesPage = data; this.loading = false; },
        error: () => { this.loading = false; this.error = 'Cannot reach the backend at http://localhost:8080/foresttech-watch.'; }
      });
  }

  search() { this.currentPage = 0; this.selectedArticle = undefined; this.loadArticles(); }
  resetFilters() { this.keyword = ''; this.category = ''; this.source = ''; this.search(); }
  changePage(page: number) {
    if (page >= 0 && this.articlesPage && page < this.articlesPage.totalPages) {
      this.currentPage = page; this.loadArticles();
    }
  }
  openArticle(article: Article) {
    this.api.article(article.id).subscribe({ next: a => this.selectedArticle = a });
  }
  showDashboard() { this.page = 'dashboard'; this.selectedArticle = undefined; this.loadDashboard(); }
  showArticles() { this.page = 'articles'; this.selectedArticle = undefined; this.loadArticles(); }
  showSources() {
    this.page = 'sources'; this.selectedArticle = undefined;
    this.api.sources().subscribe({ next: x => this.sources = x });
  }
  runCollection() {
    this.notice = 'Collecting RSS feeds…';
    this.api.collect().subscribe({
      next: result => {
        this.notice = `Collection completed: ${result.importedArticles} new article(s) imported.`;
        this.loadDashboard(); this.loadArticles();
      },
      error: () => this.notice = 'Collection failed. Check the backend console and RSS availability.'
    });
  }
  get categoryEntries() { return Object.entries(this.stats?.byCategory ?? {}); }
}
