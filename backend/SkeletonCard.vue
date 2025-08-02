<template>
    <div class="skeleton-card">
        <!-- Card Header Skeleton -->
        <div v-if="showHeader" class="skeleton-header">
            <Skeleton height="1.5rem" width="60%" class="mb-2"></Skeleton>
            <Skeleton height="1rem" width="40%"></Skeleton>
        </div>
        
        <!-- Card Content Skeleton -->
        <div class="skeleton-content">
            <!-- Main content area -->
            <div class="skeleton-main">
                <Skeleton height="2rem" width="70%" class="mb-3"></Skeleton>
                <Skeleton height="1rem" width="100%" class="mb-2"></Skeleton>
                <Skeleton height="1rem" width="90%" class="mb-2"></Skeleton>
                <Skeleton height="1rem" width="80%" class="mb-3"></Skeleton>
            </div>
            
            <!-- Stats/Info section -->
            <div v-if="showStats" class="skeleton-stats">
                <div class="row g-2">
                    <div class="col-6">
                        <Skeleton height="1.5rem" width="100%"></Skeleton>
                    </div>
                    <div class="col-6">
                        <Skeleton height="1.5rem" width="100%"></Skeleton>
                    </div>
                </div>
            </div>
            
            <!-- Action buttons -->
            <div v-if="showActions" class="skeleton-actions">
                <div class="d-flex gap-2">
                    <Skeleton height="2.5rem" width="6rem"></Skeleton>
                    <Skeleton height="2.5rem" width="6rem"></Skeleton>
                </div>
            </div>
        </div>
    </div>
</template>

<script>
import Skeleton from 'primevue/skeleton'

export default {
    name: 'SkeletonCard',
    components: {
        Skeleton
    },
    props: {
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
        }
    }
}
</script>

<style scoped>
.skeleton-card {
    background: white;
    border-radius: 12px;
    box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
    overflow: hidden;
    animation: pulse 1.5s ease-in-out infinite;
}

.skeleton-header {
    padding: 1.5rem 1.5rem 1rem;
    border-bottom: 1px solid #f0f0f0;
    background-color: #f8f9fa;
}

.skeleton-content {
    padding: 1.5rem;
}

.skeleton-main {
    margin-bottom: 1rem;
}

.skeleton-stats {
    margin-bottom: 1rem;
    padding-top: 1rem;
    border-top: 1px solid #f0f0f0;
}

.skeleton-actions {
    padding-top: 1rem;
    border-top: 1px solid #f0f0f0;
}

@keyframes pulse {
    0%, 100% {
        opacity: 1;
    }
    50% {
        opacity: 0.7;
    }
}

/* Responsive adjustments */
@media (max-width: 768px) {
    .skeleton-content {
        padding: 1rem;
    }
    
    .skeleton-header {
        padding: 1rem 1rem 0.75rem;
    }
}
</style> 