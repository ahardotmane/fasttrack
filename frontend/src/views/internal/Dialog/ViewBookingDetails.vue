<template>
    <Dialog v-model:visible="showDialog" maximizable :style="{ width: '50vw' }" :breakpoints="{ '1199px': '75vw', '575px': '90vw' }" :header="$t('BOOKING.DETAIL')" :modal="true" @after-hide="afterHide">
        <div class="container my-5">
            <div class="card mb-4">
                <div class="card-header bg-primary text-white">
                    {{ $t('BOOKING.TITLE') }}
                </div>
                <div class="card-body row">
                    <div class="col-md-6"><strong>{{$t('USER.FIRSTNAME')}}: </strong>  {{ booking.firstname }}</div>
                    <div class="col-md-6"><strong>{{$t('USER.LASTNAME')}}: </strong>  {{ booking.lastname }}</div>
                    <div class="col-md-6"><strong>{{$t('USER.EMAIL')}}: </strong>  {{ booking.email }}</div>
                    <div class="col-md-6"><strong>{{$t('USER.PHONE')}}: </strong>  {{ booking.phone }}</div>
                    <div class="col-md-6"><strong>{{$t('BOOKING.AIRPORT')}}: </strong>  {{ booking.airport }}</div>
                    <div class="col-md-6"><strong>{{$t('BOOKING.SERVICE_TYPE')}}: </strong> {{ $t('BOOKING.'+ booking.serviceType) }}</div>
                    <div class="col-md-6"><strong>{{$t('GLOBAL.STATUS')}}: </strong> {{ $t('BOOKING.'+ booking.status) }}</div>
                    <div class="col-md-6"><strong>{{$t('BOOKING.HAS_PET')}}: </strong>{{ booking.hasPet ?  $t('GLOBAL.YES') : $t('GLOBAL.NO') }}</div>
                    <div class="col-md-6"><strong>{{$t('BOOKING.LUGGAGE_NUMBER')}}: </strong>{{ booking.luggageNumber }}</div>
                    <div class="col-md-6"><strong>{{$t('BOOKING.LUGGAGE_ASSISTANCE')}}: </strong> {{ booking.luggageAssistance ?  $t('GLOBAL.YES') : $t('GLOBAL.NO') }}</div>
                    <div class="col-md-12"><strong>{{$t('BOOKING.FLIGHT_TICKET')}}: </strong> {{ booking.flightTickets }}</div>
                    <div class="col-md-12"><strong>{{$t('BOOKING.NOTE')}}: </strong> {{ booking.note }}</div>
                    <div class="col-md-12"><strong>{{$t('BOOKING.DRIVER_NOTE')}}: </strong> {{ booking.driverNote }} </div>
                </div>
            </div>
            <div class="card mb-4">
                <div class="card-header bg-success text-white">
                    {{ $t('BOOKING.PRIMARY_PASSENGER') }}
                </div>
                <div class="card-body row">
                    <div class="col-md-6"><strong>{{$t('USER.FIRSTNAME')}}: </strong>{{ booking.primaryPassenger.firstname }}</div>
                    <div class="col-md-6"><strong>{{$t('USER.LASTNAME')}}: </strong>{{ booking.primaryPassenger.lastname }}</div>
                    <div class="col-md-6"><strong>{{$t('BOOKING.BIRTHDAY')}}: </strong>{{ booking.primaryPassenger.birthDay }}</div>
                    <div class="col-md-6"><strong>{{$t('BOOKING.ADULTY_TYPE')}}: </strong>{{ $t('BOOKING.' + booking.primaryPassenger.type) }}</div>
                    <div class="col-md-6"><strong>{{$t('BOOKING.FLIGHT_TYPE')}}: </strong>{{ $t('BOOKING.' + booking.primaryPassenger.flightType) }}</div>
                    <div class="col-md-6"><strong>{{$t('BOOKING.HAS_DISABILITY')}}: </strong> {{ booking.primaryPassenger.hasDisability ?  $t('GLOBAL.YES') : $t('GLOBAL.NO') }} </div>
                    <div class="col-md-6"><strong>{{$t('USER.EMAIL')}}: </strong>  {{ booking.primaryPassenger.email }}</div>
                    <div class="col-md-6"><strong>{{$t('USER.PHONE')}}: </strong>  {{ booking.primaryPassenger.phone }}</div>
                </div>
            </div>
            <div class="card mb-4">
                <div class="card-header bg-secondary text-white"> {{ $t('BOOKING.PASSENGERS') }}</div>
                <div class="card-body">
                    <div class="table-responsive">
                        <table class="table table-sm table-hover align-middle">
                            <thead class="table-light">
                                <tr>
                                    <th>{{$t('USER.FIRSTNAME')}}</th>
                                    <th>{{$t('USER.LASTNAME')}}</th>
                                    <th>{{$t('USER.PHONE')}}</th>
                                    <th>{{$t('USER.EMAIL')}}</th>
                                    <th>{{$t('BOOKING.BIRTHDAY')}}</th>
                                    <th>{{$t('BOOKING.FLIGHT_TYPE')}}</th>
                                    <th>{{$t('BOOKING.ADULTY_TYPE')}}</th>
                                    <th>{{$t('BOOKING.HAS_DISABILITY')}}</th>
                                </tr>
                            </thead>
                            <tbody>
                                <tr v-for="(passenger, index) in booking.passengers" :key="index" >
                                    <td>{{ passenger.firstname }}</td>
                                    <td>{{ passenger.lastname }}</td>
                                    <td>{{ passenger.phone }}</td>
                                    <td>{{ passenger.email }}</td>
                                    <td>{{ passenger.birthDay }}</td>
                                    <td>{{ $t('BOOKING.' + passenger.flightType) }}</td>
                                    <td>{{ $t('BOOKING.' + passenger.type) }}</td>
                                    <td>{{ passenger.hasDisability ?  $t('GLOBAL.YES') : $t('GLOBAL.NO') }}</td>
                                </tr>
                            </tbody>
                        </table>
                    </div>
                </div>
            </div>
            <div class="card mb-4">
                <div class="card-header bg-warning">
                {{ $t('BOOKING.PLAN') }}
                </div>
                <div class="card-body">
                    <strong>{{ $t('BOOKING.PRICE') }}</strong> {{booking.plan.price}}
                </div>
            </div>
            <div class="card mb-4">
                <div class="card-header bg-info text-white">
                    {{ $t('BOOKING.CREATOR') }}
                </div>
                <div class="card-body row">
                    <div class="col-md-6"><strong>{{$t('USER.FIRSTNAME')}}: </strong>  {{ booking.creator.firstname }}</div>
                    <div class="col-md-6"><strong>{{$t('USER.LASTNAME')}}: </strong>  {{ booking.creator.lastname }}</div>
                    <div class="col-md-6"><strong>{{$t('USER.EMAIL')}}: </strong>  {{ booking.creator.email }}</div>
                    <div class="col-md-4"><strong>{{$t('GLOBAL.ACTIVE')}}: </strong> {{ booking.creator.active ? $t('GLOBAL.YES') : $t('GLOBAL.NO') }}</div>
                </div>
            </div>
        </div>
        <template #footer>
            <Button :label="$t('GLOBAL.BACK')" severity="info" icon="mdi mdi-close" text @click="showDialog=false;" />
        </template>
    </Dialog>
</template>

<script>
import { $t } from '@primevue/themes';

    export default {
        data() {
            return {
                showDialog: false,
                booking: {}
            };
        },
        methods: {
            consultBooking(data){
                this.booking = {...data};
                this.showDialog = true;
            },
            hide(){
                this.afterHide();
                this.showDialog = false;
            },
            afterHide(){
                this.booking = {};
            }
        }
    }
</script>


<style lang="css" scoped>
    
</style>