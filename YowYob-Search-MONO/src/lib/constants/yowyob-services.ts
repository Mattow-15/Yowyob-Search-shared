/**
 * Services de l'écosystème Yowyob — menu « Yowyob Products » (style Google Apps)
 */

export interface YowyobService {
  id: string;
  name: string;
  description: string;
  href: string;
  emoji: string;
  /** true = lien externe (nouvel onglet) */
  external: boolean;
}

export const YOWYOB_SERVICES: YowyobService[] = [
  {
    id: 'search',
    name: 'Search',
    description: 'Moteur de recherche',
    href: '/',
    emoji: '🔍',
    external: false,
  },
  {
    id: 'market',
    name: 'Market',
    description: 'Marketplace',
    href: 'https://market.yowyob.com',
    emoji: '🛍️',
    external: true,
  },
  {
    id: 'jobs',
    name: 'Jobs',
    description: 'Emplois & carrières',
    href: 'https://jobs.yowyob.com',
    emoji: '💼',
    external: true,
  },
  {
    id: 'immo',
    name: 'Immo',
    description: 'Immobilier',
    href: 'https://immo.yowyob.com',
    emoji: '🏠',
    external: true,
  },
  {
    id: 'tours',
    name: 'Tours',
    description: 'Voyage & tourisme',
    href: 'https://tours.yowyob.com',
    emoji: '✈️',
    external: true,
  },
  {
    id: 'connect',
    name: 'Connect',
    description: 'Réseau & communauté',
    href: 'https://connect.yowyob.com',
    emoji: '🤝',
    external: true,
  },
  {
    id: 'pay',
    name: 'Pay',
    description: 'Paiements',
    href: 'https://pay.yowyob.com',
    emoji: '💳',
    external: true,
  },
  {
    id: 'learn',
    name: 'Learn',
    description: 'Formation',
    href: 'https://learn.yowyob.com',
    emoji: '📚',
    external: true,
  },
  {
    id: 'health',
    name: 'Health',
    description: 'Santé & bien-être',
    href: 'https://health.yowyob.com',
    emoji: '🏥',
    external: true,
  },
];
