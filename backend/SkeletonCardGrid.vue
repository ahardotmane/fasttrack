<template>
    <div class="skeleton-grid">
        <div class="row g-3">
            <div 
                v-for="index in nbCards" 
                :key="index" 
                :class="getColumnClass()"
            >
                <SkeletonCard 
                    :showHeader="showHeader"
                    :showStats="showStats"
                    :showActions="showActions"
                />
            </div>
        </div>
    </div>
</template>

<script>
import SkeletonCard from './SkeletonCard.vue'

export default {
    name: 'SkeletonCardGrid',
    components: {
        SkeletonCard
    },
    props: {
        nbCards: {
            type: Number,
            default: 4
        },
        showHeader: {
            type: Boolean,
            default: true
        },
        showStats: {
            type: Boolean,
            default: false
        },
        showActions: {
            type: Boolean,
            default: false
        },
        columns: {
            type: String,
            default: 'auto', // 'auto', '2', '3', '4', '6'
            validator: (value) => ['auto', '2', '3', '4', '6'].includes(value)
        }
    },
    methods: {
        getColumnClass() {
            switch (this.columns) {
                case '2':
                    return 'col-xl-6 col-lg-6 col-md-6 col-sm-12';
                case '3':
                    return 'col-xl-4 col-lg-4 col-md-6 col-sm-12';
                case '4':
                    return 'col-xl-3 col-lg-6 col-md-6 col-sm-12';
                case '6':
                    return 'col-xl-2 col-lg-4 col-md-6 col-sm-12';
                case 'auto':
                default:
                    return 'col-xl-3 col-lg-6 col-md-6 col-sm-12';
            }
        }
    }
}
</script>

<style scoped>
.skeleton-grid {
    padding: 1rem 0;
}

/* Animation delay for staggered effect */
.skeleton-grid .row > div:nth-child(1) .skeleton-card { animation-delay: 0.1s; }
.skeleton-grid .row > div:nth-child(2) .skeleton-card { animation-delay: 0.2s; }
.skeleton-grid .row > div:nth-child(3) .skeleton-card { animation-delay: 0.3s; }
.skeleton-grid .row > div:nth-child(4) .skeleton-card { animation-delay: 0.4s; }
.skeleton-grid .row > div:nth-child(5) .skeleton-card { animation-delay: 0.5s; }
.skeleton-grid .row > div:nth-child(6) .skeleton-card { animation-delay: 0.6s; }
</style> 