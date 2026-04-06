import { describe, it, expect, vi } from 'vitest';
import { percentagensPorCategoria } from './items.service';

vi.mock('./firebase', () => ({
  db: {}
}));

vi.mock('firebase/firestore', () => ({
  collection: vi.fn(),
  getDocs: vi.fn()
}));

describe('percentagensPorCategoria', () => {
  it('should calculate percentages correctly for a basic list of products', () => {
    const produtos = [
      { categoria: 'Roupas' },
      { categoria: 'Roupas' },
      { categoria: 'Alimentos' },
      { categoria: 'Brinquedos' }
    ];

    const result = percentagensPorCategoria(produtos);

    expect(result.total).toBe(4);
    expect(result.rows).toHaveLength(3);

    // Sorts by count descending, then whatever order Object.entries gave us (which we might want to check)
    expect(result.rows[0]).toEqual({ categoria: 'Roupas', count: 2, percent: 50 });
    // Both Alimentos and Brinquedos have count 1, their order might depend on JS object keys order
    // In our test, we'll check if they are present in the rest of the array
    const sortedCategories = result.rows.map(r => r.categoria);
    expect(sortedCategories).toContain('Alimentos');
    expect(sortedCategories).toContain('Brinquedos');
  });

  it('should handle empty arrays', () => {
    const result = percentagensPorCategoria([]);
    expect(result.total).toBe(0);
    expect(result.rows).toEqual([]);
  });

  it('should handle undefined or empty categories as "Outros"', () => {
    const produtos = [
      { categoria: '' },
      { categoria: '   ' },
      {},
      { categoria: null },
      { categoria: undefined }
    ];

    const result = percentagensPorCategoria(produtos);
    expect(result.total).toBe(5);
    expect(result.rows).toHaveLength(1);
    expect(result.rows[0]).toEqual({ categoria: 'Outros', count: 5, percent: 100 });
  });

  it('should trim categories', () => {
    const produtos = [
      { categoria: ' Livros ' },
      { categoria: 'Livros' }
    ];

    const result = percentagensPorCategoria(produtos);
    expect(result.total).toBe(2);
    expect(result.rows).toHaveLength(1);
    expect(result.rows[0]).toEqual({ categoria: 'Livros', count: 2, percent: 100 });
  });

  it('should round percentages properly', () => {
    const produtos = [
      { categoria: 'A' },
      { categoria: 'A' },
      { categoria: 'B' }
    ];
    const result = percentagensPorCategoria(produtos);
    expect(result.total).toBe(3);
    expect(result.rows[0]).toEqual({ categoria: 'A', count: 2, percent: 67 });
    expect(result.rows[1]).toEqual({ categoria: 'B', count: 1, percent: 33 });
  });
});
