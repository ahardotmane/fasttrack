<template>
  <div class="w-full flex flex-col">
    <div class="w-fit mx-auto max-w-[40%]">
      <h1 class="mt-10 font-sans font-semibold text-3xl">Three ways to travel with Fast Track</h1>
      <p class="text-gray-500">
        We provide three levels of service at 300+ airports, catering to passengers of all classes.
        Please choose the level that best suits your needs below.
      </p>
    </div>
    <div class="w-fit flex flex-row gap-x-10 mx-auto my-10">
      <card-service />
      <card-service
        package-name="Gold Package"
        badge-color="#FFD700"
        subtitleColor="#000000"
        title="VIP Salon"
        subtitle="Exclusive comfort and service "
        description="Indulge in luxury at exclusive VIP Lounge, where you can enjoy premium amenities and personalized service in a shared environment. Experience the convenience of our tarmac car service, providing direct access to and from the aircraft."
      />
      <card-service
        package-name="Black Package"
        subtitleColor="#172476"
        badge-color="#000000"
        title="VIP Private Suite"
        subtitle="Unmatched luxury and privacy ✨"
        description="Elevate your journey with our VIP Private Suite, offering supreme luxury and privacy. Relax in your private room, complete with personalized services and exclusive amenities. Our direct tarmac car service ensures seamless airplane transitions."
      />
    </div>
  </div>
</template>
      
<script>
</script>
      
  <style scoped>
</style>