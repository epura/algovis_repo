import { createRouter, createWebHistory } from 'vue-router'
import Home from '@/views/Home.vue'
import AlgorithmPage from '@/views/AlgorithmPage.vue'

const routes = [
  { path: '/', name: 'Home', component: Home },
  { 
    path: '/algorithm/:id', 
    name: 'AlgorithmPage', 
    component: AlgorithmPage,
    props: true  // allows `id` to be passed as a prop
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router
