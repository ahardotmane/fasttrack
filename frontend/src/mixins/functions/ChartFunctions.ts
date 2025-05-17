export default {
  methods: {
    setPieStatistic(obj) {
      let options = {
        tooltip: {
          trigger: 'item',
          formatter: function (params) {
            const value = params.value
            const name = params.name
            const percent = params.percent
            const color = params.color
            return `
                            <div>
                              <strong style="color:${color}">${name}</strong>
                              <br>
                              Value: ${value} ${obj.label}${value > 1 ? 's' : ''}
                              <br>
                              Percentage: ${percent}%
                            </div>
                          `
          }
        },
        legend: {
          orient: 'horizontal',
          left: 'center',
          right: 'center',
          bottom: '1%',
          type: obj.scrollLegend === false ? 'plain' : 'scroll',
          tooltip: {
            show: true,
            formatter: function (params) {
              const name = params.name
              let color = '#000'
              let value = obj.data.filter((e) => e.name === name)
              if (value.length > 0) {
                color = value[0].itemStyle?.color ? value[0].itemStyle.color : '#000'
                value = value[0].value
              } else value = 0
              let percent = ''
              const givenPrc = value / obj.data.reduce((a, b) => a + b.value, 0)
              if (!givenPrc && givenPrc !== 0) percent = 'Not Defined'
              else percent = '' + (givenPrc * 100).toFixed(2) + '%'
              return `
                            <div>
                              <strong style="color:${color}">${name}</strong>
                              <br>
                              Value: ${value} ${obj.label}${value > 1 ? 's' : ''}
                              <br>
                              Percentage: ${percent}
                            </div>
                          `
            }
          }
        },
        title: {
          text: obj.title,
          left: 'center',
          top: 'center'
        },
        colorBy: 'data',
        series: [
          {
            name: '',
            type: 'pie',
            radius: ['40%', '70%'],
            avoidLabelOverlap: true,
            itemStyle: {
              borderRadius: 10,
              borderColor: '#fff',
              borderWidth: 2
            },
            label: {
              show: true,
              position: 'inner',
              formatter: function (params, e) {
                if (params.value === 0) {
                  return ''
                }
                return params.value
              }
            },
            labelLine: {
              show: false
            },
            data: obj.data
          }
        ]
      }
      if (
        obj.hideZero &&
        obj.data &&
        obj.data.reduce((total, item) => total + item.value, 0) === 0
      ) {
        options = {
          graphic: {
            type: 'text',
            left: 'center',
            top: 'center',
            style: {
              text: 'No Data Available',
              fill: '#333',
              font: 'bold 16px Arial'
            }
          }
        }
      }
      return options
    },
    setLineStatistic(obj) {
      let datasets = []
      for (let key in obj.data) {
        if(obj.data[key]?.data)
          datasets.push({
            type: 'line',
            name: key,
            data: obj.data[key].data,
            itemStyle: {
              color: obj.data[key].color ? obj.data[key].color : '#3c28e2' // Set a specific color for Dataset 1
            }
          })
      }
      if (datasets?.length === 0)
        return {
          graphic: {
            type: 'text',
            left: 'center',
            top: 'center',
            style: {
              text: 'No Data Available',
              fill: '#333',
              font: 'bold 16px Arial'
            }
          }
        }
      const options = {
        grid: { borderColor: '#fafafa', borderWidth: 1, top: 30, bottom: 50, left: 50, right: 20 },
        tooltip: {
          trigger: 'axis',
          axisPointer: {
            type: 'shadow'
          }
        },
        legend: { show: obj.showLegend !== false },
        xAxis: {
          show: !(obj.hideLabel === true),
          max: 'dataMax',
          type: 'category',
          axisTick: { alignWithLabel: true },
          data: obj.labels
        },
        yAxis: {
          type: 'value'
        },
        series: datasets
      }
      return options
    },
    setBarStatistic(obj) {
      const datasets = []
      for (const key in obj.data) {
        datasets.push({
          type: 'bar',
          name: key,
          data: obj.data[key].data,
          itemStyle: {
            color: obj.data[key].color ? obj.data[key].color : '#3c28e2' // Set a specific color for Dataset 1
          }
        })
      }
      let options = {
        grid: { borderColor: '#fafafa', borderWidth: 1, top: 30, bottom: 50, left: 50, right: 20 },
        tooltip: {
          trigger: 'axis',
          axisPointer: {
            type: 'shadow'
          }
        },
        legend: { show: obj.showLegend !== false },
        xAxis: {
          show: !(obj.hideLabel === true),
          max: 'dataMax',
          type: 'category',
          axisTick: { alignWithLabel: true },
          data: obj.labels,
          axisLabel: {
            formatter: function (value) {
              if (!obj.labelMapper) return value
              return obj.labelMapper(value)
            }
          }
        },
        yAxis: {
          type: 'value'
        },
        series: datasets
      }
      if (obj.oblique) {
        const tmp = options['xAxis']
        options['xAxis'] = options['yAxis']
        options['yAxis'] = tmp
        options['yAxis']['inverse'] = true
      }
      if (obj.labelRotate) {
        options['xAxis']['axisLabel'] = {
          interval: 0,
          rotate: 45
        }
      }
      if (obj.activateZoom) {
        options['dataZoom'] = [
          {
            type: 'inside',
            start: 0,
            end: 100
          },
          {
            start: 0,
            end: 10
          }
        ]
      }
      if (obj.isZero === true) {
        options = {
          graphic: {
            type: 'text',
            left: 'center',
            top: 'center',
            style: {
              text: 'No Data Available',
              fill: '#333',
              font: 'bold 16px Arial'
            }
          }
        }
      }
      return options
    },
    setSunburstStatistic(obj) {
      let options = {
        legend: {
          show: true,
          type: 'scroll',
          orient: 'vertical',
          left: 'right',
          top: 'center',
          height: 150
        },
        series: {
          type: 'sunburst',
          data: obj.data,
          label: {
            show: false,
            position: 'inside',
            formatter: '{b}'
          },
          emphasis: {
            label: {
              show: true,
              fontSize: 18,
              rotate: '45deg',
              fontWeight: 'bold'
            }
          },
          itemStyle: {
            borderRadius: 8,
            borderWidth: 2
          }
        },
        tooltip: {
          trigger: 'item',
          formatter: function (params) {
            const value = params.value
            const name = params.name
            const tree = params.treePathInfo
            const color = params.color
            let pourcentageText = ''
            if (tree && tree.length > 0) {
              const total = tree.filter((e) => e.name === '')
              if (total && total.length > 0)
                pourcentageText +=
                  '<br>Percentage in global: ' +
                  ((value / total[0].value) * 100).toFixed(2) +
                  '%<br>'
              if (tree.length > 2) {
                pourcentageText +=
                  'Percentage in group: ' + ((value / tree[1].value) * 100).toFixed(2) + '%'
              }
            }
            return `
                        <div>
                          <strong style="color:${color}">${name}</strong>
                          <br>
                          Value: ${value} ${obj.label}${value > 1 ? 's' : ''}
                          ${pourcentageText}
                        </div>
                      `
          }
        },
        renderLabelForZeroData: true
      }
      if (
        obj.hideZero &&
        obj.data &&
        obj.data.reduce((total, item) => total + item.value, 0) === 0
      ) {
        options = {
          graphic: {
            type: 'text',
            left: 'center',
            top: 'center',
            style: {
              text: 'No Data Available',
              fill: '#333',
              font: 'bold 16px Arial'
            }
          }
        }
      }
      return options
    },
    echartById(obj, type) {
      if (type == 'pie') return this.setPieStatistic(obj)
      if (type == 'bar') return this.setBarStatistic(obj)
      if (type === 'line') return this.setLineStatistic(obj)
      if (type === 'sunburst') return this.setSunburstStatistic(obj)
      return {}
    }
  }
}
