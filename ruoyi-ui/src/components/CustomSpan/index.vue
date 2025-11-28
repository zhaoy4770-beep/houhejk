<template>
    <span class="custom-span-style">
        <span class="custom-span-style-b"><b>|</b></span>
        <slot></slot>
    </span>
</template>
<script>
export default {
    name: "CustomSpan"
};
</script>

<style scoped>
.custom-span-style {
    color: aliceblue;
    background-color: rgba(3, 25, 74, 0.5);
    padding: 5px;
    border-radius: 5px;
    width: 100%;
    font-size: 18px;
    border-bottom: 2px solid #62a8ff;
    position: relative;
    display: block;
    /* clip-path: polygon(0 100%, 100% 100%, 90% 0, 0 0, 0 50%);  */
    clip-path: polygon(0 0, 100% 0, 90% 100%, 0 100%, 0 50%);
}


.custom-span-style-b {
    color: yellow;
    padding: 10px;
}
</style>