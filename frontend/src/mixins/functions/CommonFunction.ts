import NotificationService from '@/services/common/NotificationService'
import {R2_URL} from '@/config/env'
export default {
  methods: {
    generateR2Link(path) {
      let url = R2_URL;
      if (R2_URL.endsWith('/')) {
        url = R2_URL.slice(0, -1);
      }
      if (!path.startsWith('/')) {
        path = '/' + path;
      }
      return url + path;
    },
    removeLastEmpty(list){
      if(!list||!(list?.length>0)) return;
      const last = list[list?.length-1];
      const out = [...list];
      if(!last||last?.trim()===''){
        out.pop();
      }
      return out;
    },
    formatDate(milliseconds: any) {
      if (milliseconds === undefined || milliseconds == null) {
        return ''
      }
      return this.convertMillisecondsToDate(milliseconds)
    },
    formatDateOnly(milliseconds: any) {
      if (milliseconds === undefined || milliseconds == null) {
        return ''
      }
      return this.convertMillisecondsToDateOnly(milliseconds)
    },
    addDays(date, days) {
      const result = new Date(date);
      result.setDate(result.getDate() + days);
      return result;
    },
    getMidnight(date) {
      return new Date(date.getFullYear(), date.getMonth(), date.getDate());
    },
    getContrast(hexColor) {
      if(!hexColor) return "#000000";
      hexColor = hexColor.replace(/#/g, '')
      const r = parseInt(hexColor.substring(0, 2), 16)
      const g = parseInt(hexColor.substring(2, 4), 16)
      const b = parseInt(hexColor.substring(4, 6), 16)
      const luminance = (0.299 * r + 0.587 * g + 0.114 * b) / 255
      return luminance > 0.5 ? '#000000' : '#ffffff'
    },
    formatLongToDate(longDate) {
      const date = new Date(longDate)
      const year = date.getFullYear()
      const month = String(date.getMonth() + 1).padStart(2, '0')
      const day = String(date.getDate()).padStart(2, '0')
      const hours = String(date.getHours()).padStart(2, '0')
      const minutes = String(date.getMinutes()).padStart(2, '0')
      return `${year}-${month}-${day} ${hours}:${minutes}`
    },
    convertMillisecondsToDate(milliseconds: any) {
      if (milliseconds !== null) {
        const date = new Date(milliseconds)
        const year = date.getFullYear()
        const month = String(date.getMonth() + 1).padStart(2, '0');
        const day = String(date.getDate()).padStart(2, '0');
        return day + '/' + month + '/' + year;
      }
      return null
    },
    convertMillisecondsToDateOnly(milliseconds: any) {
      if (milliseconds !== null) {
        const date = new Date(milliseconds)
        const year = date.getFullYear()
        const month = String(date.getMonth() + 1).padStart(2, '0');
        const day = String(date.getDate()).padStart(2, '0');
        return day + '/' + month + '/' + year;
      }
      return null
    },
    copyToClipBoard(str) {
      const tempInput = document.createElement('input')
      tempInput.value = str
      document.body.appendChild(tempInput)
      tempInput.select()
      document.execCommand('copy')
      document.body.removeChild(tempInput)
      NotificationService.inform('Data copied to clipboard')
    },
    mapSize(map) {
      if (!map) return 0
      return Object.keys(map).length
    },
    getSizeFromArray(list) {
      if (!Array.isArray(list)) return 0
      return !list ? 0 : list.length
    },
    getSize(list) {
      return this.getSizeFromArray(list)
    },
    isEmpty(str) {
      if (str === undefined || str === null) {
        return true
      }
      return !str && str.trim() === ''
    },
    checkFiles(files, format) {
      if (files === undefined || files === null) {
        return []
      }
      let formats = []
      if (format !== undefined) {
        formats = ['application/vnd.openxmlformats-officedocument.spreadsheetml.sheet']
      } else {
        formats = [
          'image/jpeg',
          'application/pdf',
          'application/vnd.openxmlformats-officedocument.presentationml.presentation',
          'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet'
        ]
      }
      let validation = []
      for (let i = 0; i < files.length; i++) {
        if (!formats.includes(files[i].type)) {
          validation.push(
            'One(or more) files have an unacceptable format. Accepted: [JPEG, PPT, PDF, XLSX].'
          )
        } else {
          validation.push(true)
        }
      }
      return validation
    },
    formatNumber(num) {
      const number = parseFloat(num)
      if (number >= 1000000000) return parseInt(number / 1000000000) + 'B'
      if (number >= 1000000) return parseInt(number / 1000000) + 'M'
      if (number >= 1000) return parseInt(number / 1000) + 'K'
      return number
    },
    getDefaultValue(obj, dVal) {
      if (!obj || obj === 'NaN' || isNaN(obj)) return dVal
      return obj
    },
    getDefaultValueString(obj, dVal) {
      if (!obj) return dVal
      return obj
    },
    getDurationFromSeconds(durationInSeconds: number) {
      let days = durationInSeconds / 86400
      let hours = (durationInSeconds % 86400) / 3600
      let mins = (durationInSeconds % 3600) / 60
      const secs = parseFloat((mins * 60) % 60).toFixed(2)
      days = Math.trunc(days)
      hours = Math.trunc(hours)
      mins = Math.trunc(mins)
      if (!days && !hours && !mins && !secs) return 'Not specified'
      let out = ''
      if (days) out += `${days} day `
      if (hours) out += `${hours} hr `
      if (mins) out += `${mins} min `
      if (secs) out += `${secs} sec`
      return out
    },
    mapToNameValue(map, colors = null) {
      let out = []
      for (let key in map) {
        let el = { value: map[key], name: key }
        if (colors && colors[key]) el['itemStyle'] = { color: colors[key] }
        out.push(el)
      }
      return out
    },
    orderByKeys(arr, keys) {
      let out = []
      for (let i of keys) out.push(arr[i])
      return out
    },
    mapToNameValueGroup(map, groups, colors = null, removeChildren = false) {
      let out = []
      for (let key in map) {
        let found = false
        for (let grp in groups) {
          if (groups[grp].includes(key)) {
            found = true
            let i = false
            let j = 0
            let el = { value: 0, name: grp, children: [] }
            for (let d of out) {
              if (d['name'] === grp) {
                el = { ...d }
                i = true
                break
              }
              j++
            }
            el['value'] = el['value'] + map[key]
            let child = { value: map[key], name: key }
            if (colors && colors[key]) child['itemStyle'] = { color: colors[key] }
            el['children'].push(child)
            if (colors && colors[grp]) el['itemStyle'] = { color: colors[grp] }
            if (!i) {
              out.push(el)
            } else {
              out[j] = el
            }
          }
        }
        if (!found) {
          let el = { value: map[key], name: key }
          if (colors && colors[key]) el['itemStyle'] = { color: colors[key] }
          out.push(el)
        }
      }
      if (removeChildren)
        out.forEach((object) => {
          if (object.hasOwnProperty('children')) {
            delete object['children']
          }
        })
      return out
    },
    mapToNameValueGroup_MAP(map, colors = null) {
      let out = []
      for (let key in map) {
        let el = {}
        el['name'] = key
        el['children'] = []
        let sum = 0
        if (colors && colors[key]) el['itemStyle'] = { color: colors[key] }
        let children = map[key]
        if (children) {
          for (let i in children) {
            let smallEl = {}
            smallEl['name'] = i
            smallEl['value'] = children[i]
            sum += smallEl['value']
            if (colors && colors[i]) smallEl['itemStyle'] = { color: colors[i] }
            el['children'].push(smallEl)
          }
        }
        el['value'] = sum
        out.push(el)
      }
      return out
    },
    getInitials(str) {
      if (!str) return ''
      var words = str.split(' ')
      var initials = ''
      for (var i = 0; i < words.length; i++) {
        var word = words[i]
        if (word && word.length > 0) {
          initials += word.charAt(0).toUpperCase()
        }
      }
      return initials
    },
    titleCaseKeys(obj) {
      const result = {}
      for (const key in obj) {
        if (obj[key]) {
          const titleCaseKey = key.charAt(0).toUpperCase() + key.slice(1)
          result[titleCaseKey] = obj[key]
        }
      }

      return result
    },
    countStatus(map, status) {
      let count = 0
      for (let key in map) {
        let children = map[key]
        if (children) {
          for (let i in children) {
            if (status === i) count += children[i]
          }
        }
      }
      return count
    },
    getObjectSize(obj) {
      if (Array.isArray(obj)) return obj?.length
      return Objects.keys(obj)?.length
    },
    fromObjectToArray(obj) {
      if (!obj) return []
      return Object.keys(obj).map((e) => {
        return { value: obj[e], key: e }
      })
    },
    camelCaseToTitleCase(input) {
      if (!input) return null
      return input.replace(/([A-Z])/g, ' $1').replace(/^./, function (str) {
        return str.toUpperCase()
      })
    },
    replaceLast(str, val, replaceBy) {
      if (!str || str === '') return ''
      str = str.split('').reverse().join('')
      str = str.replace(val, replaceBy)
      return str.split('').reverse().join('')
    },
    openURL(link, includeHost = false) {
      if (link) {
        window.open(includeHost ? location.origin + link : link)
      }
    },
    uniqueArray(a){
      return Array.from(new Set(a));
    },
    updateObject(target,source){
      const keys = Object.keys(source);
      for(let key of keys){
        target[key]=source[key];
      }
    },
    checkImage(r2Url, callback) {
      const xhr = new XMLHttpRequest();
      xhr.open('HEAD', r2Url, true);

      xhr.onreadystatechange = function () {
        if (xhr.readyState === 4) {
          const contentType = xhr.getResponseHeader('Content-Type');
          if (xhr.status >= 200 && xhr.status < 400 && contentType && contentType.startsWith('image/')) {
            callback(true);
          } else {
            callback(false);
          }
        }
      };

      xhr.onerror = function () {
        callback(false);
      };

      xhr.send();
    },
    isWithinNext24Hours(dateStr) {
        const today = new Date();
        today.setHours(0, 0, 0, 0);

        const tomorrow = new Date(today);
        tomorrow.setDate(today.getDate() + 1);

        const inputDate = new Date(dateStr);
        inputDate.setHours(0, 0, 0, 0);

        return (
            inputDate.getTime() === today.getTime() ||
            inputDate.getTime() === tomorrow.getTime()
        );
    }
  }
}
