import { Component, inject, signal } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { toSignal } from '@angular/core/rxjs-interop';
import { CommonModule } from '@angular/common';
import { NgOptimizedImage } from '@angular/common';

interface Artist {
  id: number;
  name: string;
  picture: string;
  pictureSmall: string;
  pictureMedium: string;
  pictureBig: string;
  pictureXl: string;
}

interface Album {
  id: number;
  title: string;
  cover: string;
  coverSmall: string;
  coverMedium: string;
  coverBig: string;
  coverXl: string;
  artist: Artist;
}

interface Track {
  id: number;
  title: string;
  duration: number;
  preview: string;
  album: Album;
}

interface TrendingChart {
  id: number;
  track: Track;
  position: number;
  fetchedAt: string;
}

@Component({
  selector: 'app-dashboard',
  imports: [CommonModule, NgOptimizedImage],
  templateUrl: './dashboard.html',
  styleUrl: './dashboard.css',
  standalone: true,
})
export class Dashboard {
  private http = inject(HttpClient);

  top10 = signal<TrendingChart[]>([]);

  constructor() {
    const top10$ = this.http.get<TrendingChart[]>('http://localhost:8080/api/music/top10');
    this.top10 = toSignal(top10$, { initialValue: [] });
  }

  fetchChart() {
    this.http.post('http://localhost:8080/api/music/fetch', {}).subscribe(() => {
      // Reload top10
      const top10$ = this.http.get<TrendingChart[]>('http://localhost:8080/api/music/top10');
      this.top10 = toSignal(top10$, { initialValue: [] });
    });
  }
}
