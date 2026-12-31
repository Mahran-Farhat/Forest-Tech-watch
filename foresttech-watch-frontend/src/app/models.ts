export interface Article {
  id: number;
  title: string;
  description: string;
  content: string;
  url: string;
  author?: string;
  imageUrl?: string;
  category: string;
  sourceName: string;
  publishedAt: string;
  collectedAt: string;
}
export interface Page<T> {
  content: T[];
  totalElements: number;
  totalPages: number;
  number: number;
  size: number;
}
export interface DashboardStats {
  totalArticles: number;
  totalSources: number;
  activeSources: number;
  byCategory: Record<string, number>;
  latestArticles: Article[];
}
export interface FeedSource {
  id: number;
  name: string;
  url: string;
  description: string;
  enabled: boolean;
  lastFetchedAt?: string;
}
