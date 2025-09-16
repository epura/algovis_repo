<template>
  <div>
    <h1>Home Page</h1>
    <!--<router-link to="/algovis">Vai ad Algovis</router-link>-->
    <el-button type="primary"  @click="showDialog = true">+ Add new</el-button>
    
    <el-dialog
      v-model="showDialog"
      title="Add a new algorithm"
      width="800"
    >
      <el-form :model="newAlgorithm">
        <el-form-item label="Name">
          <el-input v-model="newAlgorithm.name" />
        </el-form-item>

        <el-form-item label="Code">
          <CodeEditor
            v-model:value="newAlgorithm.code"
            language="java"
            theme="vs"
            height="300"
          />
        </el-form-item>

        <el-form-item label="Complexity">
          <el-input v-model="newAlgorithm.complexity" />
        </el-form-item>

        <el-form-item label="Description">
          <el-input v-model="newAlgorithm.description" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="saveAlgorithm">Save</el-button>
        </div>
      </template>
    </el-dialog>


    <el-table :data="algorithms" style="width: 100%">
      <el-table-column prop="name" label="Name" width="150">
        <template #default="nameCol">
          <span style="font-weight: bold">{{ nameCol.row.name }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="complexity" label="Complexity" width="120">
        <template #default="complexityCol">
          <span v-html="formatComplexity(complexityCol.row.complexity)"></span>
        </template>
      </el-table-column>
      <el-table-column prop="description" label="Description" width="500" />
      <el-table-column fixed="right" label="Operations" min-width="150">
        <template #default="operations">
          <el-button link type="primary" size="small" @click="goToAlgorithm(operations.row)">
            Detail
          </el-button>
          <el-button link type="primary" size="small">Edit</el-button>
          <el-button link type="primary" size="small" @click="handleDelete(operations.row)">Delete</el-button>
        </template>
      </el-table-column>

    </el-table>
  </div>
</template>


<script>
import api from '../services/api.js'
import { ref, onMounted } from 'vue'
import { CodeEditor } from 'monaco-editor-vue3';
// Import the CSS styles
import 'monaco-editor-vue3/dist/style.css';


export default {
  components: { CodeEditor },
  setup() {
    const algorithms = ref([])

    const fetchAlgorithms = async () => {
      try {
        const response = await api.get('/algorithms')
        algorithms.value = response.data

        console.log(response.data)
      } catch (error) {
        console.error('Errore fetching algorithms:', error)
      }
    }

    onMounted(fetchAlgorithms)

    
    return { algorithms }
  },
  data() {
    return {
      showDialog: false,
      newAlgorithm: {
        name: '',
        code: '',
        complexity: '',
        description: ''
      }

    }
  },
  methods: {
    async handleDelete(row) {
      console.log("ROW");
      console.log(row);
      console.log(row.id);
      try {
        await api.delete(`/algorithms/${row.id}`)
        
        // remove from local state so UI updates
        this.algorithms = this.algorithms.filter(algo => algo.id !== row.id)

        this.$message.success("Algorithm deleted successfully") // if using ElMessage
      } catch (err) {
        console.error("Error deleting algorithm:", err)
        this.$message.error("Failed to delete algorithm")
      }
    },
    formatComplexity(str) {
      if (!str) return ''
      // replace ^number with <sup>number</sup>
      return str.replace(/\^(\d+)/g, '<sup>$1</sup>')
    },
    goToAlgorithm(row) {
      // navigate to /algorithm/<id>

      this.$router.push(`/algorithm/${row.id}`)
    },
    async saveAlgorithm() {
      try {
        const response = await api.post('/algorithms', this.newAlgorithm)
        // Update the local table with the newly created algorithm
        this.algorithms.push(response.data)

        // update your table or state as needed
        this.newAlgorithm = { name:'', code:'', complexity:'', description:'' }
        this.showDialog = false
      } catch (err) {
        console.error(err)
      }
    }
  }
}
</script>