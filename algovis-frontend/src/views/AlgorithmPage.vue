<template>
  <div v-if="algorithm">
    <h1>{{ algorithm.name }}</h1>
    <p>{{ algorithm.description }}</p>
    <p>{{ algorithm.complexity }}</p>

    <CodeEditor
        v-if="algorithm"
        v-model:value="algorithm.code"
        language="java"
        theme="vs"
        height="600"
    />
  </div>
  <div v-else><el-spin tip="Loading algorithm..." /></div>

</template>

<script>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import api from '../services/api.js'
import { CodeEditor } from 'monaco-editor-vue3';
// Import the CSS styles
import 'monaco-editor-vue3/dist/style.css';

export default {
  props: ['id'],  // get id from route
  components: { CodeEditor },
  setup(props) {
    const route = useRoute()
    const algorithm = ref(null)
    const id = Number(route.params.id)  // convert to number

    const fetchAlgorithm = async () => {
      try {
        const response = await api.get(`/algorithms/${id}`)
        algorithm.value = {...response.data}
      } catch (err) {
        console.error(err)
      }
    }

    onMounted(fetchAlgorithm)

    return { algorithm }
  }
}
</script>