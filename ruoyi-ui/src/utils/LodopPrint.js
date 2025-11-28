// LODOP打印工具类
import { Message } from 'element-ui'

// 动态引入LODOP资源
export const loadLodop = (callback) => {
    if (window.LODOP) {
        callback(window.LODOP)
        return
    }

    const head = document.head
    const script = document.createElement('script')
    script.src = process.env.BASE_URL + 'static/lodop/LodopFuncs.js'
    script.type = 'text/javascript'
    head.appendChild(script)
    // console.log(process.env.BASE_URL + 'static/lodop/LodopFuncs.js')
    script.onload = () => {
        if (window.getLodop) {
            const LODOP = window.getLodop()
            if (LODOP) {
                callback(LODOP)
            } else {
                // Message.error('没有安装LODOP打印控件，请先安装打印控件！')
            }
        }
    }
}

// 获取LODOP对象
export const getLodop = () => {
    let LODOP
    try {
        LODOP = window.getLodop()
        if (!LODOP) {
            Message.error('没有安装LODOP打印控件，请先安装打印控件！')
            return null
        }

        // 检查LODOP版本
        // console.log('LODOP版本:', LODOP.VERSION)

        // 检查可用方法
        // console.log('GET_PRINTER_INDEX方法是否存在:', typeof LODOP.GET_PRINTER_INDEX === 'function')

        return LODOP
    } catch (err) {
        Message.error('LODOP初始化失败：' + err.message)
        return null
    }
}

// 打印函数的替代实现
export const printContent = (printHeight,printType, content, printerName, silent = true) => {
    const LODOP = getLodop()
    if (!LODOP) return false

    // var version = LODOP.VERSION;
    // LODOP.SET_LICENSES("","EE0887D00FCC7D29375A695F728489A6","C94CEE276DB2187AE6B65D56B3FC2848","");
    // 设置打印任务名称
    LODOP.PRINT_INIT(printType)
    // console.log('打印任务名称:', printType)
    // 设置打印机
    if (printerName) {
        try {
            // 获取打印机列表并查找匹配的打印机
            const count = LODOP.GET_PRINTER_COUNT()
            let found = false

            for (let i = 0; i < count; i++) {
                const name = LODOP.GET_PRINTER_NAME(i)
                // console.log('打印机名称:', name)
                if (name === printerName) {
                    LODOP.SET_PRINTER_INDEX(i)
                    // console.log('设置打印机名称:', name)
                    found = true
                    break
                }
            }

            if (!found) {
                // console.log('未找到打印机:', printerName)
                Message.warning(`未找到打印机"${printerName}"，将使用默认打印机`)
            }
        } catch (err) {
            // console.error('设置打印机时出错:', err)
            Message.warning(`设置打印机失败: ${err.message}，将使用默认打印机`)
        }
    }

    // 设置打印方向 - 1表示纵向打印，2表示横向打印medication
    if (printType === '服药单') {
        // 服药单设置为横向打印
        LODOP.SET_PRINT_PAGESIZE(1, 800, 800, "User defined");
        // 在打印前处理内容，移除袋数信息
        const styledContent = `
        <style>
            body {
                width: 320px !important; 
                height: 320px !important; 
                position: relative; 
                min-height: 100%;
                font-family: 宋体;
                font-size: 22px;
                margin: 0;
                padding: 0;
            }
            .page-container {
                width: 100%;
                height: 100%;
                display: flex;
                flex-direction: column;
                padding-left: 20px; /* 添加左边距 */
            }
            /* 确保el-row和el-col正确显示 */
            .el-row {
                display: flex;
                flex-wrap: wrap;
                width: 100%;
                position: relative; /* 添加这一行 */
            }
            .el-col {
                box-sizing: border-box;
            }
            /* 确保二维码和文本在同一行 */
            .el-col-18 {
                width: 75%;
                float: left;
            }
            .visDoc2 {
                width: 65px;
                height: 22px;
                border-width: 1px 0 1px 1px;
                border-style: solid;
                border-color: #e0e0e0;
                /* box-shadow: 2px 2px 4px rgba(0, 0, 0, 0.1); */
            }
            .el-col-4 {
                width: 25%;
                float: right;
                display: flex;
                justify-content: flex-end;
                align-items: flex-start;
            }
            /* 确保二维码大小合适 */
            .el-col-4 img {
                max-width: 100%;
                height: auto;
            }
            table {
                border-collapse: collapse; 
                width: 100%;
                table-layout: fixed;
            }
            table, th, td {
                border: 1px solid black;
            }
            th, td {
                padding: 3px; 
                text-align: center; 
                font-size: 12px;
                overflow: visible;
                white-space: normal;
                word-break: break-all;
            }
            .cspan {
                font-size: 16px;
                display: inline-block;
                line-height: 25px;
            }
            .tspan {
                font-size: 16px;
                display: inline-block;
                line-height: 20px;
            }
            .rcspan {
                display: inline-block;
                position: absolute;
                // right: 20px;
            }
            /* 添加字体样式 */
            .spanFont {
                font-size: 16px;
                font-weight: bold;
            }
            /* 确保el-row和el-col正确显示 */
            .el-row {
                display: flex;
                flex-wrap: wrap;
                width: 100%;
                position: relative; /* 确保相对定位 */
                margin-bottom: 5px; /* 添加行间距 */
            }
            .el-col {
                box-sizing: border-box;
            }
            // .lcspan {
            //     width: 50%;
            //     float: left;
            // }
            /* 确保左右两列对齐 */
            .el-col-12 {
                width: 50%;
                float: left;
            }
            .usage-label, .usage-value {
                font-size: 16px;
                display: inline-block;
            }
            .age-container {
                position: absolute;
                // right: 20px;
                display: inline-block;
            }
            .age-label, .age-value {
                font-size: 16px;
                display: inline-block;
            }
            .isdaijian {
                font-size: 30px;
                display: inline-block;
                margin-left: 100px;
            }
            .rcspan {
                display: inline-block;
                position: absolute;
                // right: 20px;
            }     

            .marginbor {
                border-bottom: 1px solid #606266;
                text-align: center; 
                font-size: 16px;
                width: 100%;
            }
            /* 修改服药单中付数和代煎的样式 */
            .isdaijian .rcspan {
                display: flex !important;
                flex-wrap: nowrap !important;
                align-items: center !important;
            }
            .isdaijian .rcspan {
                flex: none !important;
                width: auto !important;
                margin-right: 20px !important;
                display: inline-block !important;
            }
            .spanFont {
                font-size: 25px;
            }
            .isdaijian .rcspan {
                display: inline-block !important;
            }
            .footer {
                position: fixed;
                bottom: 0;
                left: 0;
                width: 100%; !important;
                padding-bottom: -20px;
                padding-left: 20px; /* 添加左边距 */
                font-size: 12px;
                margin: 0;
            }
            @media print {
                html, body {
                    height: 100%;
                    width: 100%;
                    margin: 0;
                    padding: 0;
                }
                * {
                    box-sizing: border-box;
                }
                /* 打印时确保付数和代煎在同一行 */
                .isdaijian {
                    display: flex !important;
                    flex-wrap: nowrap !important;
                    align-items: center !important;
                }
                .isdaijian {
                    flex: none !important;
                    width: auto !important;
                    margin-right: 20px !important;
                    display: inline-block !important;
                }
                .isdaijian {
                    display: inline-block !important;
                }
            }
        </style>
        <div class="page-container">
            ${content}
        </div>
        <div style='position:absolute; bottom:10px; left:10px;'></div>
        `;
        // 设置打印内容
        LODOP.ADD_PRINT_HTM(0, 0, '100%', '100%', styledContent)

        // 设置打印参数 - 保持整高不变形
        LODOP.SET_PRINT_MODE("PRINT_PAGE_PERCENT", "80%");
        LODOP.SET_PRINT_MODE("FIT_TO_PAGE", true);

        // 打印
    } else if(printType === '服药单内包装'){
                // 服药单设置为横向打印
                LODOP.SET_PRINT_PAGESIZE(1, 800, 805, "User defined");
                const styledContent = `
                <style>
                    body {
                        position: relative; 
                        min-height: 100%;
                        font-family: 宋体;
                        font-size: 22px;
                        margin: 0;
                        padding: 0;
                    }
                    .inner-package {
                        min-height: 378px; /* 根据实际内容调整 */
                        padding-bootom:-10px;
                    }
                    .prescription-info {
                        padding-top: 30px;
                    }
                    .page-container {
                        width: 100%;
                        height: 100%;
                        display: flex;
                        flex-direction: column;
                        padding-left: 20px; /* 添加左边距 */
                        padding-bootom:-10px;
                    }
                    /* 确保el-row和el-col正确显示 */
                    .el-row {
                        display: flex;
                        flex-wrap: wrap;
                        width: 100%;
                        position: relative; /* 添加这一行 */
                    }
                    .tspan {
                        font-size: 16px;
                        display: inline-block;
                        line-height: 20px;
                    }
                    .el-col {
                        box-sizing: border-box;
                    }
                    /* 确保二维码和文本在同一行 */
                    .el-col-18 {
                        width: 70%;
                        float: left;
                    }
                    .el-col-4 {
                        width: 25%;
                        float: right;
                        display: flex;
                        justify-content: flex-end;
                        align-items: flex-start;
                    }
                    /* 确保二维码大小合适 */
                    .el-col-4 img {
                        max-width: 100%;
                        height: auto;
                    }
                    table {
                        border-collapse: collapse; 
                        width: 100%;
                        table-layout: fixed;
                    }
                    table, th, td {
                        border: 1px solid black;
                    }
                    th, td {
                        padding: 3px; 
                        text-align: center; 
                        font-size: 12px;
                        overflow: visible;
                        white-space: normal;
                        word-break: break-all;
                    }
                    .cspan {
                        font-size: 16px;
                        display: inline-block;
                        line-height: 25px;
                    }
                    .rcspan {
                        display: inline-block;
                        position: absolute;
                        // right: 20px;
                    }
                    /* 添加字体样式 */
                    .spanFont {
                        font-size: 16px;
                        font-weight: bold;
                    }
                    /* 确保el-row和el-col正确显示 */
                    .el-row {
                        display: flex;
                        flex-wrap: wrap;
                        width: 100%;
                        position: relative; /* 确保相对定位 */
                        margin-bottom: 5px; /* 添加行间距 */
                    }
                    .el-col {
                        box-sizing: border-box;
                    }
                    // .lcspan {
                    //     width: 50%;
                    //     float: left;
                    // }
                    /* 确保左右两列对齐 */
                    .el-col-12 {
                        width: 50%;
                        float: left;
                    }
                    .usage-label, .usage-value {
                        font-size: 16px;
                        display: inline-block;
                    }
                    .age-container {
                        position: absolute;
                        // right: 20px;
                        display: inline-block;
                    }
                    .age-label, .age-value {
                        font-size: 16px;
                        display: inline-block;
                    }
                    .isdaijian {
                        font-size: 30px;
                        display: inline-block;
                        margin-left: 100px;
                    }
                    .rcspan {
                        display: inline-block;
                        position: absolute;
                        // right: 20px;
                    }     
        
                    .marginbor {
                        border-bottom: 1px solid #606266;
                        text-align: center; 
                        font-size: 16px;
                        width: 100%;
                    }
                    /* 修改服药单中付数和代煎的样式 */
                    .isdaijian .rcspan {
                        display: flex !important;
                        flex-wrap: nowrap !important;
                        align-items: center !important;
                    }
                    .isdaijian .rcspan {
                        flex: none !important;
                        width: auto !important;
                        margin-right: 20px !important;
                        display: inline-block !important;
                    }
                    .spanFont {
                        font-size: 25px;
                    }
                    .isdaijian .rcspan {
                        display: inline-block !important;
                    }
                    @media print {
                        html, body {
                            height: 100%;
                            width: 100%;
                            margin: 0;
                            padding: 0;
                        }
                        * {
                            box-sizing: border-box;
                        }
                        /* 打印时确保付数和代煎在同一行 */
                        .isdaijian {
                            display: flex !important;
                            flex-wrap: nowrap !important;
                            align-items: center !important;
                        }
                        .isdaijian {
                            flex: none !important;
                            width: auto !important;
                            margin-right: 20px !important;
                            display: inline-block !important;
                        }
                        .isdaijian {
                            display: inline-block !important;
                        }
                    }
                </style>
                <div class="page-container">
                    ${content}
                </div>
                `;
                // 设置打印内容
                LODOP.ADD_PRINT_HTM(0, 0, '100%', '100%', styledContent)
        
                // 设置打印参数 - 保持整高不变形
                LODOP.SET_PRINT_MODE("PRINT_PAGE_PERCENT", "80%");
                LODOP.SET_PRINT_MODE("FIT_TO_PAGE", true);
                LODOP.SET_PRINT_MODE("PRINT_MAX_PAGES", 1);
                // 添加这一行，强制适应页面
                LODOP.SET_PRINT_MODE("PRINT_NOCOLLATE", 1);
    } else if(printType === '抓药单'){
                // 其他单据保持默认设置
                LODOP.SET_PRINT_PAGESIZE(1, 800, printHeight, "Custom");
                const styledContent = `
                <style>
                html, body {
                    width: 420px!important;
                    height: 400px !important;
                    margin: 0;
                    padding: 0;
                    overflow: hidden;
                    
                }
                .rowSpan {
                    
                }

                .colors {
                    font-size: 20px !important;
                }
                .fuwudb {
                    width: 100%;
                    font-size: 20px !important;
                }
                .fuwudb h2 {
                    // margin-left: -20px;
                    font-size: 35px !important;
                }
                .drug {
                    margin-left: 10px;
                }
                /* 处方笺药材名称和数量样式 */
                .drug-container {
                    display: flex;
                    align-items: center;
                    justify-content: space-between;
                    width: 100%;
                    margin: 2px 0;
                }
                .drug-name {
                    text-align: left;
                    white-space: nowrap;
                    overflow: visible;
                    flex: 1;
                    padding-right: 10px;
                }
                .drug-amount {
                    white-space: nowrap;
                    text-align: right;
                    min-width: 50px;
                }
                /* 确保表格内容不重叠 */
                table td {
                    vertical-align: middle;
        
                }
                /* 处方笺特有样式 */
                .row {
                    display: flex;
                    flex-wrap: wrap;
                }
                .column {
                    display: flex;
                    flex-direction: column;
                }
                .center {
                    align-items: center;
                }
                .left {
                    text-align: left;
                }
                .end {
                    justify-content: flex-end;
                }
                .xj {
                    margin-bottom: 2px;
                }
                .rowSpan {
                    white-space: nowrap;
                    display: inline-block;
                    font-size: 20px !important;
                }
                /* 确保药品名称和克数在同一行 */
                .drugGrab {
                    display: flex;
                    align-items: center;
                    justify-content: space-between;
                    margin: 2px 0;
                    font-size: 20px !important;
                }
                .marginbor {
                    border-bottom: 2px solid #606266 !important;
                }
                @media print {
                    html, body {
                        height: 100%;
                        width: 100%;
                        margin: 0;
                        padding: 0;
                    }
                    * {
                        box-sizing: border-box;
                    }
                }
                </style>
                <div class="page-container">
                    <div class="content-wrapper">
                        ${content.includes('<div class="footer">') ? content : content + '<div style="height: 10px;"></div>'}
                    </div>
                </div>
                <div style='position:absolute; bottom:10px; left:10px;'></div>
                `;
                // 设置打印内容
                LODOP.ADD_PRINT_HTM(0, 0, '100%', '100%', styledContent)
                // 设置打印参数 - 保持整高不变形
                LODOP.SET_PRINT_MODE("PRINT_PAGE_PERCENT", "78%");
    }
    else{
        // 其他单据保持默认设置
        LODOP.SET_PRINT_PAGESIZE(1, 0, 0, "A5");
        const styledContent = `
        <style>
        html, body {
            width: 700px;
            height: 1050px !important;
            margin: 0;
            padding: 0;
            overflow: hidden;
        }
        .rowSpan {
            
        }
        .fuwudb {
            width: 100%;
            // font-size: 15px !important;
        }
        .footer {
            position: fixed;
            bottom: 0;
            left: 0;
            width: 100%; !important;
            padding-bottom: 5px;
            font-size: 12px;
            margin: 0;
        }
        .drug {
            margin-left: 10px;
        }
        /* 处方笺药材名称和数量样式 */
        .drug-container {
            display: flex;
            align-items: center;
            justify-content: space-between;
            width: 100%;
            margin: 2px 0;
        }
        .drug-name {
            text-align: left;
            white-space: nowrap;
            overflow: visible;
            flex: 1;
            padding-right: 10px;
        }
        .drug-amount {
            white-space: nowrap;
            text-align: right;
            min-width: 50px;
        }
        /* 确保表格内容不重叠 */
        table td {
            vertical-align: middle;

        }
        /* 处方笺特有样式 */
        .row {
            display: flex;
            flex-wrap: wrap;
        }
        .column {
            display: flex;
            flex-direction: column;
        }
        .center {
            align-items: center;
        }
        .left {
            text-align: left;
        }
        .end {
            justify-content: flex-end;
        }
        .xj {
            margin-bottom: 2px;
        }
        .rowSpan {
            white-space: nowrap;
            display: inline-block;
        }
        /* 确保药品名称和克数在同一行 */
        .drugGrab {
            display: flex;
            align-items: center;
            justify-content: space-between;
            margin: 2px 0;
        }
        @media print {
            html, body {
                height: 100%;
                width: 100%;
                margin: 0;
                padding: 0;
            }
            * {
                box-sizing: border-box;
            }
        }
        </style>
        <div class="page-container">
            <div class="content-wrapper">
                ${content.includes('<div class="footer">') ? content : content + '<div style="height: 10px;"></div>'}
            </div>
        </div>
        <div style='position:absolute; bottom:10px; left:10px;'></div>
        `;
        // 设置打印内容
        LODOP.ADD_PRINT_HTM(0, 0, '100%', '100%', styledContent)
        // 设置打印参数 - 保持整高不变形
        LODOP.SET_PRINT_MODE("PRINT_PAGE_PERCENT", "71%");
    }






    // 执行打印
    if (silent) {
        return LODOP.PRINT()
    } else {
        return LODOP.PREVIEW()
    }
}