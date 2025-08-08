<template>
  <div v-if="loading" class="card reviews">
    <SkeletonTable :nbColumn="5"></SkeletonTable>
  </div>
  <div v-else class="card reviews">
    <div class="rating-filter-wrapper">
        <label for="rating-filter">{{ $t('REVIEWS.RATING') }} </label>
        <!--<select id="rating-filter" v-model="selectedFilter">
        <option v-for="filter in FILTERS" :key="filter.value ?? 'no-rate'" :value="filter.value">
            {{ filter.text }}
        </option>
        </select>-->
        <Select v-model="selectedFilter" :options="FILTERS" optionValue="value" optionLabel="text">
        </Select>
    </div>

    <div class="table-wrapper" v-if="filteredReviews.length">
        <table class="table table-hover table-striped table-bordered">
        <thead>
            <tr>
            <th>{{ $t('REVIEWS.REVIEW_BY') }}</th>
            <th>{{ $t('REVIEWS.DATE') }}</th>
            <th>{{ $t('REVIEWS.RATING') }}</th>
            <th>{{ $t('REVIEWS.COMMENT') }}</th>
            <th>{{ $t('REVIEWS.STATE') }}</th>
            <th>{{ $t('GLOBAL.ACTION') }}</th>
            </tr>
        </thead>
        <tbody>
            <tr v-for="(review, index) in paginatedReviews" :key="index">
            <td >{{ review.createdBy.firstName || review.createdBy.lastName }}</td>
            <td>{{ review.createdAt }}</td>
            <td>{{ review.rate ?? $t('REVIEWS.NO_RATING') }} ⭐</td>
            <td>
                {{ review.description.slice(0, 25)}} 
                <a v-if="review.description.length > 25" @click="openViewCommentDialog(review.description)" class="link" style="cursor: pointer;"> {{ $t('GLOBAL.SEE_MORE') }}</a>
            </td>
            <td>
              <span class="pl-4">
                <Tag v-if="review.hidden" :value="$t('GLOBAL.YES')" severity="danger" class="mb-2"></Tag>
                <Tag v-else :value="$t('GLOBAL.NO')" severity="success" class="mb-2"></Tag>
              </span>
            </td>
            <td>
              <HideIcon @update:isHidden="hideReview(index)"/>
            </td>
            </tr>
        </tbody>
        </table>
        <PaginationComponent :total="filteredReviews?.length" v-model="pagination" />
    </div>
    <div v-else class="empty-skelet-container">
      <el-empty :description="$t('GLOBAL.EMPTY')" />
    </div>
    <ViewFullText ref="viewReviewComment"/>
</div>

</template>

<script>
import { FILTERS } from '@/utils/RatingUtils';
import { paginateData } from "@/utils/globalFunctions.ts";
import notificationService from '@/services/common/NotificationService'
import ReviewService from '@/services/business/ReviewService';
import ViewFullText from '../Dialog/ViewFullText.vue';
import SkeletonTable from '../CommonSkeleton/SkeletonTable.vue';

export default {
  name: 'RatingTable',
  components:{ ViewFullText, SkeletonTable},
  emits: ['update:isHidden'],
  data() {
    return {
      selectedFilter: 'All',
      pagination: {
        currentPage: 1,
        pageSize: 5
      },
      reviews: [],
      FILTERS,
      reviewService: new ReviewService(this),
      viewReviewComment: null,
      loading: false,
    };
  },
  computed: {
    filteredReviews() { 
      if (this.selectedFilter === 'All') return this.reviews;
      return this.reviews.filter(r => r.rate === this.selectedFilter);
    },
    paginatedReviews() {
      return paginateData(this.filteredReviews, this.pagination.pageSize, this.pagination.currentPage);
    }
  },
  methods: {
    fetReviews(){
      this.reviews = this.reviewService.getReviews({
        beforeSend: () => { this.loading = true },
        onSuccess: (data) => { 
          this.reviews = data;
        },
        onError: (error) => {},
        onComplete: () => { this.loading = false },
      });
    },
    hideReview(index) {
      const text = this.paginatedReviews[index].hidden
        ? this.$t('REVIEWS.CONFIRM_UNHIDE')
        : this.$t('REVIEWS.CONFIRM_HIDE');

      notificationService.confirm(text, {
        done: () => {
          this.reviewService.hideReview(this.paginatedReviews[index].id, {
            onSuccess: (response) => {
              this.paginatedReviews[index].hidden = response.hidden;
              notificationService.inform(this.$t('REVIEWS.HIDDEN_SUCCES'));
            },
            onError: (error) => {}
          });
        },
        cancel: () => {
          notificationService.inform(this.$t('GLOBAL.CANCEL'));
        },
      });
    },
    openViewCommentDialog(comment){
      this.$refs.viewReviewComment.consultComment(comment, this.$t('REVIEWS.COMMENT'));  
    },
  },
  created() {
    this.fetReviews();
  }
};

</script>

<style scoped>

.reviews {
  max-width: 100%;
  padding: 1rem;
  font-family: sans-serif;
}

.rating-filter-wrapper {
  display: flex;
  flex-direction: column;
  align-items: flex-start;
  margin-bottom: 1.5rem;
}

.rating-filter-wrapper label {
  font-weight: bold;
}

#rating-filter {
  width: 100%;
  padding: 0.5rem;
  font-size: 0.7rem;
  border-radius: 6px;
  border: 1px solid var(--fs-silver-color);
  background-color: var(--fs-lightGrey-color);
}

#rating-filter option, select {
  color: var(--fs-jetBlack-color) !important;
  font-weight: bold;
}

.table-wrapper {
  overflow-x: auto;
}

.review-table {
  width: 100%;
  border-collapse: collapse;
  min-width: 500px;
}

.review-table th, .review-table td {
  border: 1px solid var(--fs-lightGrey-color);
  padding: 0.75rem;
  text-align: left;
  vertical-align: top;
}

.review-table th {
  background-color: var(--fs-bg-color);
  font-weight: bold;
}

@media (min-width: 600px) {
  .rating-filter-wrapper {
    flex-direction: row;
    align-items: center;
    gap: 1rem;
  }

  #rating-filter {
    width: auto;
  }
}
</style>
