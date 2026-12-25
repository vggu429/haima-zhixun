<!-- 403 无权限页（手册 4.1 的对照表里要求跳 /403，但没给这个页面，这里补上） -->
<template>
  <h2>403 · 无权限</h2>
  <p>你没有访问该资源的权限，请联系管理员开通。</p>
  <p><RouterLink to="/project/list">返回项目列表</RouterLink></p>
</template>