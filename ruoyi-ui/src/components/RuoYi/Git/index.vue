<template>
  <div>
    <svg-icon icon-class="github" @click="goto" />
  </div>
</template>

<script>
export default {
  name: 'RuoYiGit',
  data() {
    return {
      url: 'https://gitee.com/dromara/智慧中药房配送'
    }
  },
  methods: {
    goto() {
      window.open(this.url)
    }
  }
}
</script>
