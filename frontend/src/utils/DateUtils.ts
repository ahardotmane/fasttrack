

export const RANGE_SHORTCUTS = [
    {
        text: 'Today',
        value: () => {
            const start = new Date()
            start.setHours(0, 0, 0, 0)
            const end = new Date()
            end.setHours(23, 59, 59, 999)
            return [start, end]
        },
    },
    {
        text: 'Yesterday',
        value: () => {
            const end = new Date()
            const start = new Date()
            start.setDate(start.getDate() - 1)
            end.setDate(end.getDate() - 1)
            return [start, end]
        },
    },
    {
        text: 'Last week',
        value: () => {
            const end = new Date()
            const start = new Date()
            start.setTime(start.getTime() - 3600 * 1000 * 24 * 7)
            return [start, end]
        },
    },
    {
        text: 'This month',
        value: () => {
            const end = new Date()
            const start = new Date(end.getFullYear(), end.getMonth(), 1)
            return [start, end]
        },
    },
    {
        text: 'Last month',
        value: () => {
            const end = new Date()
            const start = new Date()
            start.setTime(start.getTime() - 3600 * 1000 * 24 * 30)
            return [start, end]
        },
    },
    {
        text: 'Last 3 months',
        value: () => {
            const end = new Date()
            const start = new Date()
            start.setTime(start.getTime() - 3600 * 1000 * 24 * 90)
            return [start, end]
        },
    },
    {
        text: 'This year',
        value: () => {
            const end = new Date()
            const start = new Date(end.getFullYear(), 0, 1)
            return [start, end]
        },
    },
    {
        text: 'Last year',
        value: () => {
            const end = new Date(new Date().getFullYear() - 1, 11, 31)
            const start = new Date(new Date().getFullYear() - 1, 0, 1)
            return [start, end]
        },
    }
  ];