import { createRouter, createWebHistory } from 'vue-router';
import { useAuth } from '../stores/auth';
import SignIn from '../components/SignIn.vue';
import Settings from '../components/Settings.vue';
import MyDashboard from '../components/MyDashboard.vue';

// Dynamic imports for module components
import Markets from '../components/Markets.vue';
import MarketDetail from '../components/MarketDetail.vue';
import Stocks from '../components/Stocks.vue';
import StockDetail from '../components/StockDetail.vue';
import Traders from '../components/Traders.vue';
import TraderDetail from '../components/TraderDetail.vue';
import Transactions from '../components/Transactions.vue';
import TransactionDetail from '../components/TransactionDetail.vue';
import Portfolios from '../components/Portfolios.vue';
import PortfolioDetail from '../components/PortfolioDetail.vue';
import PortfolioItems from '../components/PortfolioItems.vue';
import PortfolioItemDetail from '../components/PortfolioItemDetail.vue';
import NewsArticles from '../components/NewsArticles.vue';
import NewsArticleDetail from '../components/NewsArticleDetail.vue';
import Authors from '../components/Authors.vue';
import AuthorDetail from '../components/AuthorDetail.vue';
import ArticleComments from '../components/ArticleComments.vue';
import ArticleCommentDetail from '../components/ArticleCommentDetail.vue';
import Watchlists from '../components/Watchlists.vue';
import WatchlistDetail from '../components/WatchlistDetail.vue';
import WatchlistItems from '../components/WatchlistItems.vue';
import WatchlistItemDetail from '../components/WatchlistItemDetail.vue';
import MarketSectors from '../components/MarketSectors.vue';
import MarketSectorDetail from '../components/MarketSectorDetail.vue';
import StockSectors from '../components/StockSectors.vue';
import StockSectorDetail from '../components/StockSectorDetail.vue';
import Dividends from '../components/Dividends.vue';
import DividendDetail from '../components/DividendDetail.vue';
import Exchanges from '../components/Exchanges.vue';
import ExchangeDetail from '../components/ExchangeDetail.vue';
import MarketExchanges from '../components/MarketExchanges.vue';
import MarketExchangeDetail from '../components/MarketExchangeDetail.vue';
import Analysts from '../components/Analysts.vue';
import AnalystDetail from '../components/AnalystDetail.vue';
import AnalystRecommendations from '../components/AnalystRecommendations.vue';
import AnalystRecommendationDetail from '../components/AnalystRecommendationDetail.vue';
import EconomicIndicators from '../components/EconomicIndicators.vue';
import EconomicIndicatorDetail from '../components/EconomicIndicatorDetail.vue';
import StockIndicators from '../components/StockIndicators.vue';
import StockIndicatorDetail from '../components/StockIndicatorDetail.vue';

const routes = [
  {
    path: '/',
    name: 'home',
    redirect: '/dashboard'
  },
  {
    path: '/dashboard',
    name: 'Dashboard',
    component: MyDashboard
  },
  
  // Dynamic module routes
  {
    path: '/markets',
    name: 'Markets',
    component: Markets
  },
  {
    path: '/market/:id',
    name: 'MarketDetail',
    component: MarketDetail,
    props: true
  },
  {
    path: '/stocks',
    name: 'Stocks',
    component: Stocks
  },
  {
    path: '/stock/:id',
    name: 'StockDetail',
    component: StockDetail,
    props: true
  },
  {
    path: '/traders',
    name: 'Traders',
    component: Traders
  },
  {
    path: '/trader/:id',
    name: 'TraderDetail',
    component: TraderDetail,
    props: true
  },
  {
    path: '/transactions',
    name: 'Transactions',
    component: Transactions
  },
  {
    path: '/transaction/:id',
    name: 'TransactionDetail',
    component: TransactionDetail,
    props: true
  },
  {
    path: '/portfolios',
    name: 'Portfolios',
    component: Portfolios
  },
  {
    path: '/portfolio/:id',
    name: 'PortfolioDetail',
    component: PortfolioDetail,
    props: true
  },
  {
    path: '/portfolioItems',
    name: 'PortfolioItems',
    component: PortfolioItems
  },
  {
    path: '/portfolioItem/:id',
    name: 'PortfolioItemDetail',
    component: PortfolioItemDetail,
    props: true
  },
  {
    path: '/newsArticles',
    name: 'NewsArticles',
    component: NewsArticles
  },
  {
    path: '/newsArticle/:id',
    name: 'NewsArticleDetail',
    component: NewsArticleDetail,
    props: true
  },
  {
    path: '/authors',
    name: 'Authors',
    component: Authors
  },
  {
    path: '/author/:id',
    name: 'AuthorDetail',
    component: AuthorDetail,
    props: true
  },
  {
    path: '/articleComments',
    name: 'ArticleComments',
    component: ArticleComments
  },
  {
    path: '/articleComment/:id',
    name: 'ArticleCommentDetail',
    component: ArticleCommentDetail,
    props: true
  },
  {
    path: '/watchlists',
    name: 'Watchlists',
    component: Watchlists
  },
  {
    path: '/watchlist/:id',
    name: 'WatchlistDetail',
    component: WatchlistDetail,
    props: true
  },
  {
    path: '/watchlistItems',
    name: 'WatchlistItems',
    component: WatchlistItems
  },
  {
    path: '/watchlistItem/:id',
    name: 'WatchlistItemDetail',
    component: WatchlistItemDetail,
    props: true
  },
  {
    path: '/marketSectors',
    name: 'MarketSectors',
    component: MarketSectors
  },
  {
    path: '/marketSector/:id',
    name: 'MarketSectorDetail',
    component: MarketSectorDetail,
    props: true
  },
  {
    path: '/stockSectors',
    name: 'StockSectors',
    component: StockSectors
  },
  {
    path: '/stockSector/:id',
    name: 'StockSectorDetail',
    component: StockSectorDetail,
    props: true
  },
  {
    path: '/dividends',
    name: 'Dividends',
    component: Dividends
  },
  {
    path: '/dividend/:id',
    name: 'DividendDetail',
    component: DividendDetail,
    props: true
  },
  {
    path: '/exchanges',
    name: 'Exchanges',
    component: Exchanges
  },
  {
    path: '/exchange/:id',
    name: 'ExchangeDetail',
    component: ExchangeDetail,
    props: true
  },
  {
    path: '/marketExchanges',
    name: 'MarketExchanges',
    component: MarketExchanges
  },
  {
    path: '/marketExchange/:id',
    name: 'MarketExchangeDetail',
    component: MarketExchangeDetail,
    props: true
  },
  {
    path: '/analysts',
    name: 'Analysts',
    component: Analysts
  },
  {
    path: '/analyst/:id',
    name: 'AnalystDetail',
    component: AnalystDetail,
    props: true
  },
  {
    path: '/analystRecommendations',
    name: 'AnalystRecommendations',
    component: AnalystRecommendations
  },
  {
    path: '/analystRecommendation/:id',
    name: 'AnalystRecommendationDetail',
    component: AnalystRecommendationDetail,
    props: true
  },
  {
    path: '/economicIndicators',
    name: 'EconomicIndicators',
    component: EconomicIndicators
  },
  {
    path: '/economicIndicator/:id',
    name: 'EconomicIndicatorDetail',
    component: EconomicIndicatorDetail,
    props: true
  },
  {
    path: '/stockIndicators',
    name: 'StockIndicators',
    component: StockIndicators
  },
  {
    path: '/stockIndicator/:id',
    name: 'StockIndicatorDetail',
    component: StockIndicatorDetail,
    props: true
  },

  // Core application routes
  {
    path: '/signin',
    name: 'SignIn',
    component: SignIn
  },
//  {
//    path: '/users',
//    name: 'Users',
//    component: Users,
//    meta: { requiresAuth: true }
//  },
  {
    path: '/settings',
    name: 'Settings',
    component: Settings,
    meta: { requiresAuth: true }
  },
  {
    path: '/:pathMatch(.*)*',
    redirect: '/dashboard'
  }
];

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes,
  scrollBehavior(to, from, savedPosition) {
    return savedPosition || { top: 0 };
  }
});

// Navigation guard for authentication
router.beforeEach((to, from, next) => {
  const auth = useAuth();
  
  if (to.meta.requiresAuth && !auth.isAuthenticated) {
    next({ name: 'SignIn', query: { redirect: to.fullPath } });
  } else if (to.name === 'SignIn' && auth.isAuthenticated) {
    next({ name: 'Dashboard' });
  } else {
    next();
  }
});

export default router;
