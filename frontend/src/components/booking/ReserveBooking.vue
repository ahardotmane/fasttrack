<template lang="">
    <Stepper v-model:value="step" class="basis-[40rem] booking-container">
        <StepList>
            <Step v-slot="{ activateCallback, value, a11yAttrs }" asChild :value="1">
                <div class="flex flex-row flex-auto gap-2" v-bind="a11yAttrs.root">
                    <el-tooltip effect="dark" :content="$t('BOOKING.SERVICE')" placement="top">
                        <button class="bg-transparent border-0 inline-flex flex-col gap-2">
                            <span :class="getStepClass(value)">
                                <v-icon>mdi-toolbox-outline</v-icon>
                            </span>
                        </button>
                        <span>{{value}}. {{$t('BOOKING.SERVICE')}}</span>
                    </el-tooltip>
                    <Divider />
                </div>
            </Step>
            <Step v-slot="{ activateCallback, value, a11yAttrs }" asChild :value="2">
                <div class="flex flex-row flex-auto gap-2 pl-2" v-bind="a11yAttrs.root">
                    <el-tooltip effect="dark" :content="$t('BOOKING.FLIGHT_INFORMATION')" placement="top">
                        <button class="bg-transparent border-0 inline-flex flex-col gap-2">
                            <span :class="getStepClass(value)">
                                <v-icon>mdi-airplane</v-icon>
                            </span>
                        </button>
                    </el-tooltip>
                    <Divider />
                </div>
            </Step>
            <Step v-slot="{  value, a11yAttrs }" asChild :value="3">
                <div class="flex flex-row flex-auto gap-2 pl-2" v-bind="a11yAttrs.root">
                    <el-tooltip effect="dark" :content="$t('BOOKING.PASSENGER_DETAILS')" placement="top">
                        <button class="bg-transparent border-0 inline-flex flex-col gap-2">
                            <span :class="getStepClass(value)">
                                <v-icon>mdi-seat-passenger</v-icon>
                            </span>
                        </button>
                    </el-tooltip>
                    <Divider />
                </div>
            </Step>
            <Step v-slot="{ activateCallback, value, a11yAttrs }" asChild :value="4">
                <div class="flex flex-row pl-2" v-bind="a11yAttrs.root">
                    <el-tooltip effect="dark" :content="$t('BOOKING.CONTACT_INFORMATION')" placement="top">
                        <button class="bg-transparent border-0 inline-flex flex-col gap-2">
                            <span :class="getStepClass(value)">
                                <v-icon>mdi-card-account-phone</v-icon>
                            </span>
                        </button>
                        <span>{{value}}. {{$t('BOOKING.CONTACT_INFORMATION')}}</span>
                    </el-tooltip>
                </div>
            </Step>
        </StepList>
        <div class="d-flex flex-mobile gap-2 items-start no-cursor">
            <StepPanels class="w-full">
                <!-- *********************STEP 1*************** -->
                <StepPanel v-slot="{ activateCallback }" :value="1">
                        <div class="w-full bg-gray-50 min-h-[200px] d-flex flex-center flex-column gap-2 rounded-lg p-6 border border-gray-200">
                            <span>{{$t('BOOKING.TYPE_TO',{type:$t('BOOKING.'+this.form.type)})}}</span>
                            <h3>{{getAirportByCode(this.form.airport)?.name}}</h3>
                            <div class="d-flex w-full flex-evently mt-2 flex-aligned">
                                <div class="d-flex flex-column flex-aligned gap-small">
                                    <div class="d-flex flex-aligned gap-1">
                                        <i class="pi pi-calendar"></i>
                                        <span class="text-gray-700 f-bold">{{$t('BOOKING.SERVICE_DATE')}}</span>
                                    </div>
                                    <span>{{formatDate(this.form.date)}}</span>
                                </div>
                                <div class="d-flex flex-column flex-aligned gap-small">
                                    <div class="d-flex flex-aligned gap-1">
                                        <i class="pi pi-map-marker"></i>
                                        <span class="text-gray-700 f-bold">{{$t('BOOKING.CITY')}}</span>
                                    </div>
                                    <span>{{getAirportByCode(this.form.airport)?.city}}</span>
                                </div>
                                <div class="d-flex flex-column flex-aligned gap-small">
                                    <div class="d-flex flex-aligned gap-1">
                                        <i class="pi pi-users"></i>
                                        <span class="text-gray-700 f-bold">{{$t('BOOKING.PASSENGERS')}}</span>
                                    </div>
                                    <div class="d-flex flex-center gap-1">
                                        <Chip class="bg-primary text-white py-1 px-4">
                                            <span>{{$t('BOOKING.ADULT')}}:</span>
                                            <span class="ml-2 font-medium">{{totalAdult}}</span>
                                        </Chip>
                                        <Chip class="bg-primary text-white py-1 px-4" v-if="totalChild">
                                            <span>{{$t('BOOKING.CHILD')}}:</span>
                                            <span class="ml-2 font-medium">{{totalChild}}</span>
                                        </Chip>
                                        <Chip class="bg-primary text-white py-1 px-4" v-if="totalBaby">
                                            <span>{{$t('BOOKING.BABY')}}:</span>
                                            <span class="ml-2 font-medium">{{totalBaby}}</span>
                                        </Chip>
                                    </div>
                                </div>
                            </div>
                        </div>
                        <div class="d-flex flex-column gap-3 mt-3">
                            <h5 class="mx-auto text-center">{{$t('BOOKING.SELECT_YOUR_SERVICE')}}</h5>
                            <span class="f-bold text-red text-center" v-if="errors.planId">{{errors.planId}}</span>
                            <div @click="form.planId=item.id" class="p-4 rounded shadow border-l-4 bg-white pointer" :class="{'border-b-4 border-primary':form.planId==item.id}" :style="{ borderLeftColor: item?.desc?.color+'!important' }" v-for="(item) in displayPlans" :key="item.id">
                                <div class="d-flex flex-between">
                                    <div class="d-flex flex-aligned gap-4">
                                        <RadioButton v-model="form.planId" :value="item.id" size="large" />
                                        <h4>{{item.desc?.title}}</h4>
                                    </div>
                                    <h4>{{calculatePrice(item.id)}} {{selectedCurrency}}</h4>
                                </div>
                                <p class="pre-line ml-4" :style="{color:item?.desc?.color}">
                                    {{item.desc?.shortDesc}}
                                </p>
                                <p class="pre-line ml-4">
                                    {{item.desc?.desc}}
                                </p>
                                <div v-for="feature in item.desc?.features" :key="feature.title" class="transition-shadow duration-300">
                                    <div class="flex items-center">
                                        <div class="p-3" :style="{ backgroundColor: feature.bg }">
                                            <v-icon>{{feature.icon}}</v-icon>
                                        </div>
                                        <h3 class="text-sm">{{ feature.title }}</h3>
                                    </div>
                                </div>
                            </div>
                        </div>
                        <div class="flex pt-6 justify-end">
                            <Button :label="$t('GLOBAL.NEXT')" icon="pi pi-arrow-right" iconPos="right" @click="goFrom1()" :disabled="!this.form.planId" />
                        </div>
                    </StepPanel>

                    
                    <!-- *********************STEP 2*************** -->
                    <StepPanel v-slot="{ activateCallback }" :value="2">
                        <div class="flex flex-col gap-2 mx-auto my-2">
                            <div class="text-center mt-4 mb-4 text-xl font-semibold">{{$t('BOOKING.SELECT_YOUR_FLIGHT_TICKETS')}}</div>
                            <h5 v-if="isConnection">{{$t('BOOKING.ARRIVAL')}}:</h5>
                            <div class="flex flex-aligned gap-2 flex-mobile">
                                <Select filter :virtualScrollerOptions="{ itemSize: 38 }" class="w-full" v-model="airline1" :placeholder="$t('BOOKING.SELECT_AIRLINE'+(isConnection?'_ARRIVAL':''))" :options="availableAirlines"  optionLabel="name" optionValue="IATA">
                                    <template #option="slotProps">
                                        <div class="flex items-center gap-small">
                                            <img v-if="slotProps.option.imageUrl" class="airline-flag" :src="slotProps.option.imageUrl"/>
                                            <span>{{ slotProps.option.name }}</span>
                                        </div>
                                    </template>
                                </Select>
                                <InputGroup>
                                    <InputGroupAddon>{{''+(airline1??'')}}</InputGroupAddon>
                                    <InputText v-model="form.flightTickets[0]" class="w-full" :class="{ 'p-invalid': errors.flightTickets && errors.flightTickets[0] }" :placeholder="$t('BOOKING.TICKET')" />
                                </InputGroup>
                            </div>
                            <small v-if="errors.flightTickets && errors.flightTickets[0]" class="text-danger">{{ errors.flightTickets[0] }}</small>
                            <h5 v-if="isConnection">{{$t('BOOKING.DEPARTURE')}}:</h5>
                            <div v-if="isConnection" class="flex flex-aligned gap-2 flex-mobile">
                                <Select filter :virtualScrollerOptions="{ itemSize: 38 }" class="w-full" v-model="airline2" :placeholder="$t('BOOKING.SELECT_AIRLINE_DEPARTURE')" :options="availableAirlines"  optionLabel="name" optionValue="IATA">
                                    <template #option="slotProps">
                                        <div class="flex items-center gap-small">
                                            <img v-if="slotProps.option.imageUrl" class="airline-flag" :src="slotProps.option.imageUrl"/>
                                            <span>{{ slotProps.option.name }}</span>
                                        </div>
                                    </template>
                                </Select>
                                <InputGroup>
                                    <InputGroupAddon>{{''+(airline2??'')}}</InputGroupAddon>
                                    <InputText v-model="form.flightTickets[1]" :class="{ 'p-invalid': errors.flightTickets && errors.flightTickets[1] }" class="w-full" :placeholder="$t('BOOKING.TICKET')" />
                                </InputGroup>
                            </div>
                            <small v-if="errors.flightTickets && errors.flightTickets[1]" class="text-danger"> {{ errors.flightTickets[1] }} </small>
                        </div>
                        <div class="flex w-100 justify-between">
                            <Button :label="$t('GLOBAL.BACK')" severity="secondary" icon="pi pi-arrow-left" @click="activateCallback(1)" />
                            <Button :label="$t('GLOBAL.NEXT')" icon="pi pi-arrow-right" iconPos="right" @click="goFrom2()" />
                        </div>
                    </StepPanel>
                    
                    <!-- *********************STEP 3*************** -->
                     <StepPanel v-slot="{ activateCallback }" :value="3">
                        <div class="flex flex-col gap-6">
                            <el-alert :title="$t('BOOKING.ALERT_PASSENGER')" type="warning" class="w-full" />
                            <!-- Primary Passenger -->
                            <Card class="shadow-md rounded-2xl">
                            <template #title>
                                <i class="pi pi-user"></i> <span class="font-semibold text-lg">{{$t('BOOKING.PRIMARY_PASSENGER')}}</span>
                            </template>
                            <template #content>
                                <div class="grid grid-cols-1 md:grid-cols-2 gap-4">
                                    <!-- Firstname -->
                                    <div>
                                        <label class="block text-sm font-medium">{{$t('GLOBAL.FIRSTNAME')}}</label>
                                        <InputText
                                        v-model="form.primaryPassengerRequest.firstname"
                                        :invalid="!!errors.primaryPassengerRequest.firstname"
                                        :placeholder="$t('PLACEHOLDER.FIRSTNAME')"
                                        class="w-full"
                                        />
                                        <small v-if="errors.primaryPassengerRequest.firstname" class="text-danger">
                                        {{$t(errors.primaryPassengerRequest.firstname)}}
                                        </small>
                                    </div>

                                    <!-- Lastname -->
                                    <div>
                                        <label class="block text-sm font-medium">{{$t('GLOBAL.LASTNAME')}}</label>
                                        <InputText
                                        v-model="form.primaryPassengerRequest.lastname"
                                        :invalid="!!errors.primaryPassengerRequest.lastname"
                                        :placeholder="$t('PLACEHOLDER.LASTNAME')"
                                        class="w-full"
                                        />
                                        <small v-if="errors.primaryPassengerRequest.lastname" class="text-danger">
                                        {{$t(errors.primaryPassengerRequest.lastname)}}
                                        </small>
                                    </div>

                                    <!-- Birthday -->
                                    <div>
                                        <label class="block text-sm font-medium">{{$t('GLOBAL.BIRTHDAY')}}</label>
                                        <Calendar showIcon :maxDate="new Date()" iconDisplay="input" v-model="form.primaryPassengerRequest.birthDay" :invalid="!!errors.primaryPassengerRequest.birthDay" :placeholder="$t('PLACEHOLDER.BIRTHDAY')" class="w-full" dateFormat="dd/mm/yy" />
                                        <small v-if="errors.primaryPassengerRequest.birthDay" class="text-danger">
                                        {{$t(errors.primaryPassengerRequest.birthDay)}}
                                        </small>
                                    </div>

                                    <!-- Email -->
                                    <div>
                                        <label class="block text-sm font-medium">{{$t('GLOBAL.EMAIL')}}</label>
                                        <InputText
                                        v-model="form.primaryPassengerRequest.email"
                                        :invalid="!!errors.primaryPassengerRequest.email"
                                        :placeholder="$t('PLACEHOLDER.EMAIL')"
                                        class="w-full"
                                        />
                                        <small v-if="errors.primaryPassengerRequest.email" class="text-danger">
                                        {{$t(errors.primaryPassengerRequest.email)}}
                                        </small>
                                    </div>

                                    <!-- Phone -->
                                    <div>
                                        <label class="block text-sm font-medium">{{$t('GLOBAL.PHONE')}}</label>
                                        <PhoneNumberInput v-model:phone="form.primaryPassengerRequest.phone.number" v-model:code="form.primaryPassengerRequest.phone.countryCode" :invalid="!!errors.primaryPassengerRequest.phone.number"/>
                                        <small v-if="errors.primaryPassengerRequest.phone.number" class="text-danger">
                                        {{$t(errors.primaryPassengerRequest.phone.number)}}
                                        </small>
                                    </div>

                                    <!-- Flight Class -->
                                    <div>
                                        <label class="block text-sm font-medium">{{$t('BOOKING.FLIGHT_CLASS')}} ({{$t('GLOBAL.OPTIONAL')}})</label>
                                        <Dropdown
                                        v-model="form.primaryPassengerRequest.flightType"
                                        :options="classes"
                                        optionLabel="name"
                                        optionValue="value"
                                        :placeholder="$t('PLACEHOLDER.FLIGHT_CLASS')"
                                        class="w-full"
                                        >
                                            <template #option="slotProps">
                                                <span>{{ $t(slotProps.option.name) }}</span>
                                            </template>
                                            <template #value="slotProps">
                                                <span v-if="slotProps.value">{{ $t('BOOKING.'+slotProps.value) }}</span>
                                                <span v-else>{{slotProps.placeholder}}</span>
                                            </template>
                                        </Dropdown>
                                    </div>

                                    <!-- Disability -->
                                    <div class="flex items-center gap-2 mt-4">
                                        <ToggleSwitch v-model="form.primaryPassengerRequest.hasDisability" :binary="true" />
                                        <label>{{$t('BOOKING.HAS_DISABILITY_LABEL')}}</label>
                                    </div>
                                </div>
                            </template>
                            </Card>

                            <!-- Other Passengers -->
                            <div class="flex flex-col gap-4">
                            <div class="flex justify-between items-center">
                                <h3 class="font-semibold text-lg">{{$t('BOOKING.OTHER_PASSENGERS')}}</h3>
                                <Button icon="pi pi-plus" :label="$t('GLOBAL.ADD')" class="p-button-sm" @click="addPassenger('ADULT',true)" />
                            </div>

                            <div v-for="(p, index) in form.passengersRequest" :key="index" class="relative">
                                <Card class="shadow rounded-xl">
                                <template #title>
                                    <div class="flex justify-between items-center">
                                        <span class="font-medium"><i class="pi pi-user"></i> {{$t('BOOKING.PASSENGER')}} {{ index + 1 }}</span>
                                        <el-popconfirm width="300" :icon="InfoFilled" icon-color="var(--fs-primary-color)" :title="$t('BOOKING.REMOVE_PASSENGER_CONFIRM')" @confirm="removePassenger(index)">
                                            <template #reference>
                                                <Button icon="pi pi-trash" severity="danger" text rounded size="sm" />
                                            </template>
                                            <template #actions="{ confirm, cancel }">
                                                <el-button size="small" @click="cancel">{{$t('GLOBAL.NO')}}</el-button>
                                                <el-button type="danger" size="small" @click="confirm">
                                                    {{$t('GLOBAL.YES')}}
                                                </el-button>
                                            </template>
                                        </el-popconfirm>
                                        
                                    </div>
                                </template>
                                <template #content>
                                    <div class="grid grid-cols-1 md:grid-cols-2 gap-4">
                                        <div class="flex flex-wrap gap-4 w-full col-span-full">
                                            <div class="flex items-center gap-2">
                                                <RadioButton v-model="p.type"  :inputId="'ADULT'+index" value="ADULT" />
                                                <label :for="'ADULT'+index">{{$t('BOOKING.ADULT_LABEL')}}</label>
                                            </div>
                                            <div class="flex items-center gap-2">
                                                <RadioButton v-model="p.type"  :inputId="'CHILD'+index" :value="'CHILD'" />
                                                <label :for="'CHILD'+index">{{$t('BOOKING.CHILD_LABEL')}}</label>
                                            </div>
                                            <div class="flex items-center gap-2">
                                                <RadioButton v-model="p.type"  :inputId="'BABY'+index" value="BABY" />
                                                <label :for="'BABY'+index">{{$t('BOOKING.BABY_LABEL')}}</label>
                                            </div>
                                        </div>
                                        <!-- Firstname -->
                                        <div>
                                            <label class="block text-sm font-medium">{{$t('GLOBAL.FIRSTNAME')}}</label>
                                            <InputText
                                            v-model="p.firstname"
                                            :invalid="!!errors.passengersRequest[index]?.firstname"
                                            :placeholder="$t('PLACEHOLDER.FIRSTNAME')"
                                            class="w-full"
                                            />
                                            <small v-if="errors.passengersRequest[index]?.firstname" class="text-danger">
                                            {{$t(errors.passengersRequest[index].firstname)}}
                                            </small>
                                        </div>

                                        <!-- Lastname -->
                                        <div>
                                            <label class="block text-sm font-medium">{{$t('GLOBAL.LASTNAME')}}</label>
                                            <InputText
                                            v-model="p.lastname"
                                            :invalid="!!errors.passengersRequest[index]?.lastname"
                                            :placeholder="$t('PLACEHOLDER.LASTNAME')"
                                            class="w-full"
                                            />
                                            <small v-if="errors.passengersRequest[index]?.lastname" class="text-danger">
                                            {{$t(errors.passengersRequest[index].lastname)}}
                                            </small>
                                        </div>

                                        <!-- Birthday -->
                                        <div>
                                            <label class="block text-sm font-medium">{{$t('GLOBAL.BIRTHDAY')}}</label>
                                            <Calendar showIcon :maxDate="new Date()" iconDisplay="input" v-model="p.birthDay" :invalid="!!errors.passengersRequest[index]?.birthDay" :placeholder="$t('PLACEHOLDER.BIRTHDAY')" class="w-full" dateFormat="dd/mm/yy" />
                                            <small v-if="errors.passengersRequest[index]?.birthDay" class="text-danger">
                                            {{$t(errors.passengersRequest[index].birthDay)}}
                                            </small>
                                        </div>
                                        <div>
                                            <label class="block text-sm font-medium">{{$t('BOOKING.FLIGHT_CLASS')}} ({{$t('GLOBAL.OPTIONAL')}})</label>
                                            <Dropdown v-model="p.flightType" :options="classes" optionLabel="name" optionValue="value" class="w-full" :placeholder="$t('PLACEHOLDER.FLIGHT_CLASS')">
                                                <template #option="slotProps">
                                                    <span>{{ $t(slotProps.option.name) }}</span>
                                                </template>
                                                <template #value="slotProps">
                                                    <span v-if="slotProps.value">{{ $t('BOOKING.'+slotProps.value) }}</span>
                                                    <span v-else>{{slotProps.placeholder}}</span>
                                                </template>
                                            </Dropdown>
                                        </div>
                                        <div class="flex items-center gap-2 mt-4">
                                            <ToggleSwitch v-model="p.hasDisability" :binary="true" />
                                            <label>{{$t('BOOKING.HAS_DISABILITY_LABEL')}}</label>
                                        </div>
                                    </div>
                                </template>
                                </Card>
                            </div>
                            </div>
                        </div>

                        <!-- Navigation Buttons -->
                        <div class="flex w-100 justify-between mt-6">
                            <Button :label="$t('GLOBAL.BACK')" severity="secondary" icon="pi pi-arrow-left" @click="activateCallback(2)" />
                            <Button :label="$t('GLOBAL.NEXT')" icon="pi pi-arrow-right" iconPos="right" @click="goFromPassengers(4)" />
                        </div>
                    </StepPanel>

                    <StepPanel v-slot="{ activateCallback }" :value="4">
                        <div class="flex flex-col gap-6">

                            <!-- Contact Info -->
                            <Card class="shadow-md rounded-2xl">
                            <template #title>
                                <div class="d-flex flex-aligned gap-1">
                                    <i class="pi pi-id-card"></i>
                                    <span class="font-semibold text-lg">{{$t('BOOKING.CONTACT_INFO')}}</span>
                                </div>
                            </template>
                            <template #content>
                                <div class="grid grid-cols-1 md:grid-cols-2 gap-4">

                                <!-- Firstname -->
                                <div>
                                    <label class="block text-sm font-medium">{{$t('GLOBAL.FIRSTNAME')}}</label>
                                    <InputText
                                    v-model="form.firstname"
                                    :invalid="!!errors.firstname"
                                    :placeholder="$t('PLACEHOLDER.FIRSTNAME')"
                                    class="w-full"
                                    />
                                    <small v-if="errors.firstname" class="text-danger">
                                    {{$t(errors.firstname)}}
                                    </small>
                                </div>

                                <!-- Lastname -->
                                <div>
                                    <label class="block text-sm font-medium">{{$t('GLOBAL.LASTNAME')}}</label>
                                    <InputText
                                    v-model="form.lastname"
                                    :invalid="!!errors.lastname"
                                    :placeholder="$t('PLACEHOLDER.LASTNAME')"
                                    class="w-full"
                                    />
                                    <small v-if="errors.lastname" class="text-danger">
                                    {{$t(errors.lastname)}}
                                    </small>
                                </div>

                                <!-- Email -->
                                <div>
                                    <label class="block text-sm font-medium">{{$t('GLOBAL.EMAIL')}}</label>
                                    <InputText v-model="form.email" :invalid="!!errors.email" :placeholder="$t('PLACEHOLDER.EMAIL')" class="w-full"/>
                                    <small v-if="errors.email" class="text-danger">
                                    {{$t(errors.email)}}
                                    </small>
                                </div>

                                <!-- Phone -->
                                <div>
                                    <label class="block text-sm font-medium">{{$t('GLOBAL.PHONE')}}</label>
                                    <PhoneNumberInput v-model:phone="form.phone.number" v-model:code="form.phone.countryCode" :invalid="!!errors.phone.number"/>
                                    <small v-if="errors.phone.number" class="text-danger">
                                    {{$t(errors.phone.number)}}
                                    </small>
                                </div>
                                </div>
                            </template>
                            </Card>

                            <!-- Additional Info -->
                            <Card class="shadow-md rounded-2xl">
                            <template #title>
                                <div class="d-flex flex-aligned gap-1">
                                    <i class="pi pi-info-circle"></i>
                                    <span class="font-semibold text-lg">{{$t('BOOKING.ADDITIONAL_INFO')}}</span>
                                </div>
                            </template>
                            <template #content>
                                <div class="grid grid-cols-1 md:grid-cols-2 gap-4">
                                    <div class="d-flex flex-aligned gap-2 flex-between col-span-full">
                                        <!-- Luggage Number -->
                                        <div class="d-flex flex-column">
                                            <div class="d-flex gap-4 flex-aligned  border-1">
                                                <Button icon="pi pi-minus" @click="if(form.luggageNumber>0) form.luggageNumber--;" severity="primary" text rounded size="md" />
                                                <span class="f-bold">{{form.luggageNumber}} {{$t('BOOKING.LUGGAGE'+(form.luggageNumber>1?'S':''))}}</span>
                                                <Button icon="pi pi-plus" @click="form.luggageNumber++;" severity="primary" text rounded size="md" />
                                            </div>
                                        </div>

                                        <!-- Luggage Assistance -->
                                        <div class="flex items-center gap-2 mt-4">
                                            <ToggleSwitch v-model="form.luggageAssistance" :binary="true" />
                                            <label>{{$t('BOOKING.LUGGAGE_ASSISTANCE')}}</label>
                                        </div>

                                        <!-- Has Pet -->
                                        <div class="flex items-center gap-2 mt-4">
                                            <ToggleSwitch v-model="form.hasPet" :binary="true" />
                                            <label>{{$t('BOOKING.HAS_PET')}}</label>
                                        </div>
                                    </div>

                                    <!-- Note -->
                                    <div class="col-span-full">
                                        <label class="block text-sm font-medium">{{$t('BOOKING.NOTE')}}</label>
                                        <Textarea auto-resize style="resize: none" v-model="form.note" :placeholder="$t('PLACEHOLDER.NOTE')" :rows="5" class="w-full"/>
                                    </div>

                                    <!-- Driver Note -->
                                    <div class="col-span-full">
                                        <label class="block text-sm font-medium">{{$t('BOOKING.DRIVER_NOTE')}}</label>
                                        <Textarea auto-resize style="resize: none" v-model="form.driverNote" :placeholder="$t('PLACEHOLDER.DRIVER_NOTE')" :rows="5" class="w-full"/>
                                    </div>
                                </div>
                            </template>
                            </Card>
                            <div class="flex items-center gap-2 col-span-full w-full">
                                <Checkbox v-model="form.acceptMarketing" inputId="acceptMarketing" binary />
                                <label for="acceptMarketing"> {{$t('BOOKING.ACCEPT_MARKETING_LABEL')}} </label>
                            </div>
                            <div class="flex items-center gap-2 col-span-full w-full">
                                <Checkbox v-model="acceptPolicies" inputId="acceptPolicies" binary  />
                                <label for="acceptPolicies"> {{$t('BOOKING.ACCEPT_POLICIES')}} </label>
                            </div>

                        </div>

                        <!-- Navigation Buttons -->
                        <div class="flex w-100 justify-between mt-6">
                            <Button :label="$t('GLOBAL.BACK')" severity="secondary" icon="pi pi-arrow-left" @click="activateCallback(3)" />
                            <el-tooltip :disabled="acceptPolicies" effect="dark" :content="$t('BOOKING.ACCEPT_POLICIES_FIRST')" placement="top" >
                                <Button :label="$t('GLOBAL.SEND')" :disabled="!acceptPolicies" severity="success" icon="pi pi-check-circle" iconPos="right" @click="goFromContactInfo()" />
                            </el-tooltip>
                        </div>
                    </StepPanel>
            </StepPanels>
            <div class="d-flex flex-column gap-2 booking-card-contact ">
                <div class="w-full bg-gray-50 min-h-[200px] d-flex flex-column gap-2 rounded-lg p-6 border border-gray-200" v-if="selectedPlan">
                    <h5 class="f-bold">{{selectedPlan.desc?.title}}</h5>
                    <span class="text-secondary">{{getAirportByCode(this.form.airport)?.name}}</span>

                    <div class="d-flex gap-1">
                        <div class="d-flex flex-aligned gap-1">
                            <i class="pi pi-calendar"></i>
                            <span class="text-gray-700 f-bold">{{$t('BOOKING.SERVICE_DATE')}}:</span>
                        </div>
                        <span>{{formatDate(this.form.date)}}</span>
                    </div>

                    <div class="d-flex gap-1">
                        <div class="d-flex flex-aligned gap-1">
                            <i class="pi pi-map-marker"></i>
                            <span class="text-gray-700 f-bold">{{$t('BOOKING.CITY')}}:</span>
                        </div>
                        <span>{{getAirportByCode(this.form.airport)?.city}}</span>
                    </div>

                    <div class="d-flex gap-1">
                        <div class="d-flex flex-aligned gap-1">
                            <i :class="'mdi mdi-'+iconByType"></i>
                            <span class="text-gray-700 f-bold">{{$t('BOOKING.'+form.type)}}</span>
                        </div>
                    </div>

                    <Divider/>
                    <div class="d-flex flex-between" v-if="totalAdult>0">
                        <div class="d-flex items-center gap-1">
                            <span>{{totalAdult}} {{$t('BOOKING.ADULT'+(totalAdult>1?'S':''))}}</span>
                            <span>({{totalAdult}}x{{getFormattedPrice(selectedPlan.priceAdult)}})</span>
                        </div>
                        <span class="f-bold">
                            {{getFormattedPrice(selectedPlan.priceAdult*totalAdult)}}{{getCurrencySymbol(selectedCurrency)}}
                        </span>
                    </div>

                    <div class="d-flex flex-between" v-if="totalChild>0">
                        <div class="d-flex items-center gap-1">
                            <span>{{totalChild}} {{$t('BOOKING.CHILD'+(totalChild>1?'S':''))}}</span>
                            <span>({{totalChild}}x{{getFormattedPrice(selectedPlan.priceMinor)}})</span>
                        </div>
                        <span class="f-bold">
                            {{getFormattedPrice(selectedPlan.priceMinor*totalChild)}}{{getCurrencySymbol(selectedCurrency)}}
                        </span>
                    </div>

                    <div class="d-flex flex-between" v-if="totalBaby>0">
                        <div class="d-flex items-center gap-1">
                            <span>{{totalBaby}} {{$t('BOOKING.BABY'+(totalBaby>1?'S':''))}}</span>
                            <span>({{totalBaby}}x{{getFormattedPrice(selectedPlan.priceBaby)}})</span>
                        </div>
                        <span class="f-bold">
                            {{getFormattedPrice(selectedPlan.priceBaby*totalBaby)}}{{getCurrencySymbol(selectedCurrency)}}
                        </span>
                    </div>

                    <div class="d-flex flex-between">
                        <div class="d-flex items-center gap-1">
                            <span class="f-bold">{{$t('GLOBAL.TOTAL')}}</span>
                        </div>
                        <span class="f-bold">
                            {{getFormattedPrice(selectedPlan.priceBaby*totalBaby+selectedPlan.priceMinor*totalChild+selectedPlan.priceAdult*totalAdult)}}{{getCurrencySymbol(selectedCurrency)}}
                        </span>
                    </div>
                </div>
                <ContactCard class="w-full" />
            </div>
        </div>
    </Stepper>
    <AuthenticationDialog ref="dialogAuth" />
</template>
<script>
import ContactCard from '@/components/home/questions/ContactCard.vue';
import NotificationService from '@/services/common/NotificationService';
import { InfoFilled } from '@element-plus/icons-vue';
import PhoneNumberInput from '@/components/inputs/PhoneNumberInput.vue';
import SessionService from '@/services/common/SessionService';
import AuthenticationDialog from '@/components/booking/AuthenticationDialog.vue';
import OldData from '@/mixins/booking/OldData';
import BookingService from '@/services/business/BookingService'


export default {
    mixins:[OldData],
    components:{ContactCard,InfoFilled,PhoneNumberInput,AuthenticationDialog},
    data() {
        return {
            airline1:null,
            airline2:null,
            acceptPolicies:false,
            step: 1,
            form:{
                airport: null,
                type: null, 
                date: null,
                flightTickets: [],
                luggageNumber: 0,
                luggageAssistance: false,
                hasPet: false,
                note: null,
                driverNote: null,
                firstname: null,
                lastname: null,
                email: null,
                phone: {
                    countryCode: null,
                    number: null,
                },
                primaryPassengerRequest: {
                    firstname: null,
                    lastname: null,
                    birthDay: null,
                    email: null,
                    phone: {
                        countryCode: null,
                        number: null,
                    },
                    flightType: null,
                    type: "ADULT",
                    hasDisability: false
                },
                passengersRequest: [],
                planId: null,
                acceptMarketing: true
            },
            errors:{
                airport: null,
                type: null,
                date: null,
                luggageNumber: null,
                luggageAssistance: null,
                flightTickets: null,
                hasPet: null,
                note: null,
                driverNote: null,
                firstname: null,
                lastname: null,
                email: null,
                phone: {
                    countryCode: null,
                    number: null,
                },
                primaryPassengerRequest: {
                    firstname: null,
                    lastname: null,
                    birthDay: null,
                    email: null,
                    phone: {
                    countryCode: null,
                    number: null,
                    },
                    flightType: null,
                    type: null,
                    hasDisability: null,
                },
                passengersRequest: [],
                planId: null,
                acceptMarketing: null
            },
            classes:[
                {name:'BOOKING.FIRST',value:"FIRST"},
                {name:'BOOKING.BUSINESS',value:"BUSINESS"},
                {name:'BOOKING.ECONOMY',value:"ECONOMY"},
            ],
            copyFirstTime:false,
            bookingService: new BookingService(this)
        }
    },
    computed: {
        iconByType(){
            if(this.form.type=='ARRIVAL') return "airplane-landing";
            if(this.form.type=='DEPARTURE') return "airplane-takeoff";
            return "swap-horizontal";
        },
        totalAdult(){
            return (this.form.passengersRequest?.filter(e=>e.type=='ADULT')?.length??0)+1;
        },
        totalChild(){
            return this.form.passengersRequest?.filter(e=>e.type=='CHILD')?.length??0;
        },
        totalBaby(){
            return this.form.passengersRequest?.filter(e=>e.type=='BABY')?.length??0;
        },
        availablePlans(){
            return this.getServicesByAirport(this.form?.airport);
        },
        displayPlans(){
            return this.availablePlans?.map(e=>{return {...e,desc:this.getPlanDescription(e.code)}})
        },
        isConnection(){
            return this.form.type == "CONNECTION";
        },
        selectedPlan(){
            return this.displayPlans?.filter(e=>e.id===this.form.planId)?.[0]??null;
        }
    },
    methods: {
        getStepClass(value){
            return [
                'rounded-full w-12 h-12 inline-flex items-center justify-center',
                {   'bg-primary text-primary-contrast border-primary': value == this.step, 
                    'border-surface-200 dark:border-surface-700  border-2': value > this.step,
                    'bg-success text-success-contrast border-success': value<this.step
                }
            ]
        },
        addPassenger(type,notify) {
            this.form.passengersRequest.push({
                firstname: null,
                lastname: null,
                birthDay: null,
                flightType: null,  
                type,
                hasDisability: false,
            });
            if(notify){
                NotificationService.warningSwal(this.$t('GLOBAL.WARNING'),this.$t('BOOKING.WARN_ADDING_PASSENGER'))
            }
        },
        removePassenger(index) {
            this.form.passengersRequest.splice(index, 1);
        },
        populateFormFromOldData(oldData) {
            this.form.airport = oldData.airport ?? null;
            this.form.type = oldData.type ?? null;
            this.form.email = oldData.email ?? null;
            this.form.date = oldData.date ?? null;
            this.form.flightTickets = [""]
            this.form.primaryPassengerRequest.email = oldData.email ?? null;

            if(oldData.type=="CONNECTION")
            {
                this.form.flightTickets.push("");
            }

            this.form.passengersRequest = [];

            const extraAdults = (oldData.passengerCount ?? 1) - 1;
            for (let i = 0; i < extraAdults; i++) {
                this.addPassenger("ADULT");
            }

            // add children
            const children = oldData.childrenCount ?? 0;
            for (let i = 0; i < children; i++) {
                this.addPassenger("CHILD");
            }

            // add babies
            const babies = oldData.babyCount ?? 0;
            for (let i = 0; i < babies; i++) {
                this.addPassenger("BABY");
            }
        },
        calculatePrice(planId){
            const plan = this.availablePlans.filter(e=>e.id===planId)?.[0]??null;
            if(plan==null) return null;
            return this.getFormattedPrice(plan.priceAdult*this.totalAdult+this.totalChild*plan.priceMinor+this.totalBaby*plan.priceBaby)
        },
        validate1(){
            this.errors.planId = null;
            const ids = this.availablePlans.map(e=>e.id);
            if(!this.form.planId||!ids.includes(this.form.planId)){
                this.errors.planId = this.$t('REQUIRED.SERVICE_REQUIRED');
                NotificationService.error(this.errors.planId)
                return false;
            }
            return true;
        },
        goFrom1(){
            if(this.validate1()){
                this.step++;
            }
        },
        validate2() {
            this.errors.flightTickets = [];

            if (!this.form.flightTickets[0]) {
                this.errors.flightTickets[0] = this.$t('REQUIRED.TICKET_REQUIRED');
                NotificationService.error(this.errors.flightTickets[0]);
                return false;
            }

            if (this.isConnection && !this.form.flightTickets[1]) {
                this.errors.flightTickets[1] = this.$t('REQUIRED.TICKET_REQUIRED');
                NotificationService.error(this.errors.flightTickets[1]);
                return false;
            }

            return true;
        },
        goFrom2() {
            if (this.validate2()) {
                this.step++;
            }
        },
        validatePassengers() {
            let valid = true; // final result

            // --- helper: calculate age from birthDay ---
            const calculateAge = (birthDay) => {
                const birth = new Date(birthDay);
                if (isNaN(birth)) return null;
                const today = new Date();
                let age = today.getFullYear() - birth.getFullYear();
                const m = today.getMonth() - birth.getMonth();
                if (m < 0 || (m === 0 && today.getDate() < birth.getDate())) {
                    age--;
                }
                return age;
            };

            // --- reset errors ---
            this.errors.primaryPassengerRequest = {
                firstname: null,
                lastname: null,
                birthDay: null,
                email: null,
                phone: { countryCode: null, number: null },
                flightType: null,
                type: null,
                hasDisability: null,
            };
            this.errors.passengersRequest = [];

            // --- validate primary passenger ---
            const p = this.form.primaryPassengerRequest;

            if (!p.firstname) {
                this.errors.primaryPassengerRequest.firstname = this.$t('REQUIRED.FIRSTNAME_REQUIRED');
                NotificationService.error(this.errors.primaryPassengerRequest.firstname);
                valid = false;
            }

            if (!p.lastname) {
                this.errors.primaryPassengerRequest.lastname = this.$t('REQUIRED.LASTNAME_REQUIRED');
                if (valid) NotificationService.error(this.errors.primaryPassengerRequest.lastname);
                valid = false;
            }

            if (!p.birthDay) {
                this.errors.primaryPassengerRequest.birthDay = this.$t('REQUIRED.BIRTHDAY_REQUIRED');
                if (valid) NotificationService.error(this.errors.primaryPassengerRequest.birthDay);
                valid = false;
            } else {
                const age = calculateAge(p.birthDay);
                if (age === null || age < 0) {
                    this.errors.primaryPassengerRequest.birthDay = this.$t('REQUIRED.BIRTHDAY_INVALID');
                    if (valid) NotificationService.error(this.errors.primaryPassengerRequest.birthDay);
                    valid = false;
                } else if (p.type === 'BABY' && (age < 0 || age >= 2)) {
                    this.errors.primaryPassengerRequest.birthDay = this.$t('REQUIRED.BABY_AGE_INVALID');
                    if (valid) NotificationService.error(this.errors.primaryPassengerRequest.birthDay);
                    valid = false;
                } else if (p.type === 'CHILD' && (age < 2 || age > 12)) {
                    this.errors.primaryPassengerRequest.birthDay = this.$t('REQUIRED.CHILD_AGE_INVALID');
                    if (valid) NotificationService.error(this.errors.primaryPassengerRequest.birthDay);
                    valid = false;
                } else if (p.type === 'ADULT' && age < 12) {
                    this.errors.primaryPassengerRequest.birthDay = this.$t('REQUIRED.ADULT_AGE_INVALID');
                    if (valid) NotificationService.error(this.errors.primaryPassengerRequest.birthDay);
                    valid = false;
                }
            }

            if (!p.email || !/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(p.email)) {
                this.errors.primaryPassengerRequest.email = this.$t('REQUIRED.EMAIL_REQUIRED');
                if (valid) NotificationService.error(this.errors.primaryPassengerRequest.email);
                valid = false;
            }

            if (!p.phone?.countryCode || !p.phone?.number) {
                this.errors.primaryPassengerRequest.phone.number = this.$t('REQUIRED.PHONE_REQUIRED');
                if (valid) NotificationService.error(this.errors.primaryPassengerRequest.phone.number);
                valid = false;
            }

            // --- validate additional passengers ---
            for (let i = 0; i < this.form.passengersRequest.length; i++) {
                const passenger = this.form.passengersRequest[i];
                this.errors.passengersRequest[i] = {
                    firstname: null,
                    lastname: null,
                    birthDay: null,
                    email: null,
                    phone: { countryCode: null, number: null },
                    flightType: null,
                    type: null,
                    hasDisability: null,
                };

                if (!passenger.firstname) {
                    this.errors.passengersRequest[i].firstname = this.$t('REQUIRED.FIRSTNAME_REQUIRED');
                    if (valid) NotificationService.error(this.errors.passengersRequest[i].firstname);
                    valid = false;
                }

                if (!passenger.lastname) {
                    this.errors.passengersRequest[i].lastname = this.$t('REQUIRED.LASTNAME_REQUIRED');
                    if (valid) NotificationService.error(this.errors.passengersRequest[i].lastname);
                    valid = false;
                }

                if (!passenger.birthDay) {
                    this.errors.passengersRequest[i].birthDay = this.$t('REQUIRED.BIRTHDAY_REQUIRED');
                    if (valid) NotificationService.error(this.errors.passengersRequest[i].birthDay);
                    valid = false;
                } else {
                    const age = calculateAge(passenger.birthDay);
                    if (age === null || age < 0) {
                        this.errors.passengersRequest[i].birthDay = this.$t('REQUIRED.BIRTHDAY_INVALID');
                        if (valid) NotificationService.error(this.errors.passengersRequest[i].birthDay);
                        valid = false;
                    } else if (passenger.type === 'BABY' && (age < 0 || age >= 2)) {
                        this.errors.passengersRequest[i].birthDay = this.$t('REQUIRED.BABY_AGE_INVALID');
                        if (valid) NotificationService.error(this.errors.passengersRequest[i].birthDay);
                        valid = false;
                    } else if (passenger.type === 'CHILD' && (age < 2 || age > 12)) {
                        this.errors.passengersRequest[i].birthDay = this.$t('REQUIRED.CHILD_AGE_INVALID');
                        if (valid) NotificationService.error(this.errors.passengersRequest[i].birthDay);
                        valid = false;
                    } else if (passenger.type === 'ADULT' && age < 12) {
                        this.errors.passengersRequest[i].birthDay = this.$t('REQUIRED.ADULT_AGE_INVALID');
                        if (valid) NotificationService.error(this.errors.passengersRequest[i].birthDay);
                        valid = false;
                    }
                }
            }

            return valid;
        },

        goFromPassengers() {
            if (this.validatePassengers()) {
                const primary = this.form.primaryPassengerRequest;
                this.step++;
                if(this.copyFirstTime) return;
                this.form.firstname = primary.firstname;
                this.form.lastname = primary.lastname;
                this.form.email = primary.email;
                this.form.phone = {
                    countryCode: primary.phone?.countryCode ?? null,
                    number: primary.phone?.number ?? null,
                };
                this.copyFirstTime=true;
            }
        },
        validateContactInfo() {
            let valid = true;

            // Reset errors
            this.errors.firstname = null;
            this.errors.lastname = null;
            this.errors.email = null;
            this.errors.phone.countryCode = null;
            this.errors.phone.number = null;

            // Firstname
            if (!this.form.firstname) {
                this.errors.firstname = this.$t('REQUIRED.FIRSTNAME_REQUIRED');
                NotificationService.error(this.errors.firstname);
                valid = false;
            }

            // Lastname
            if (!this.form.lastname) {
                this.errors.lastname = this.$t('REQUIRED.LASTNAME_REQUIRED');
                if(valid) NotificationService.error(this.errors.lastname);
                valid = false;
            }

            // Email
            if (!this.form.email || !/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(this.form.email)) {
                this.errors.email = this.$t('REQUIRED.EMAIL_REQUIRED');
                if(valid) NotificationService.error(this.errors.email);
                valid = false;
            }

            // Phone
            if (!this.form.phone.countryCode) {
                this.errors.phone.countryCode = this.$t('REQUIRED.PHONE_REQUIRED');
                if(valid) NotificationService.error(this.errors.phone.countryCode);
                valid = false;
            }
            if (!this.form.phone.number) {
                this.errors.phone.number = this.$t('REQUIRED.PHONE_REQUIRED');
                if(valid) NotificationService.error(this.errors.phone.number);
                valid = false;
            }

            return valid;
        },
        goFromContactInfo() {
            if (this.validateContactInfo()) {
                if(!this.validate1()){
                    this.step = 1;
                    return;
                }
                if(!this.validate2()){
                    this.step = 2;
                    return;
                }
                if(!this.validatePassengers()){
                    this.step = 3;
                    return;
                }
                if(!SessionService.isAuthenticated()){
                    NotificationService.warning(this.$t('AUTH.AUTHENTICATION_REQUIRED'))
                    this.$refs.dialogAuth.open();
                    return;
                }
                const toSend = {...this.form}
                toSend['flightTickets'] = [...this.form.flightTickets]
                toSend.flightTickets[0] = this.airline1+this.form.flightTickets[0];
                if(toSend.flightTickets[1]){
                    toSend.flightTickets[1] = this.airline2+this.form.flightTickets[1];
                }
                this.bookingService.book({
                    beforeSend:()=>{
                        
                    },
                    onComplete:()=>{
                        
                    },
                    onSuccess:(data)=>{
                        this.setOldData(null);
                        this.$router.replace({ path: '/thank-you', query: { id:data.id,price:data.price } });
                    },
                    onError:(err)=>{
                    
                    }
                },toSend);
            }
        }
    },
    created(){
        if(!this.oldData){
            this.$router.replace({name:"Home"});
            return;
        }
        this.populateFormFromOldData(this.oldData);
    }
}
</script>
<style lang="css" scoped>
.booking-container{
    max-width: 1300px;
    width: 100%;
    padding:20px;
    @apply mx-auto;
}
.booking-card-contact{
    margin-top:0.875rem;
}
.airline-flag{
    width: 25px;
    height: 25px;
}
</style>