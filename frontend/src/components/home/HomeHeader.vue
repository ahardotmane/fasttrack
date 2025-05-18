<template>
    <HeaderComponent class="home-header d-flex flex-center">
            <div class="home-header-container d-flex">
                <div class="d-flex flex-columns flex-center">
                    <div class="home-header-title">
                        Lorem ipsum dolor sit amet unde <span class="primary">Amazon</span> adipiscing eiusmod
                    </div>
                    <div class="home-header-description">
                        Sed ut perspiciatis unde omnis iste natus error sit voluptatem accusantium doloremque laudantium, totam rem aperiam, eaque ipsa quae ab illo inventore veritatis et quasi architecto beatae vitae dicta sunt explicabo. Nemo enim ipsam voluptatem quia voluptas sit aspernatur aut odit aut fugit, sed quia consequuntur magni dolores eos qui ratione voluptatem sequi nesciunt. Neque porro quisquam est, qui dolorem ipsum quia dolor sit amet, consectetur
                    </div>
                    <div class="home-header-btns">
                        <router-link to="/">
                            <primary-btn class="home-btn" >
                                Get started
                            </primary-btn>
                        </router-link>
                        <router-link to="/">
                            <outlined-btn type="primary" class="home-btn">
                                Reach Out
                            </outlined-btn>
                        </router-link>
                    </div>
                </div>
            </div>
        </HeaderComponent>
</template>
<style>
header.home-header {
    min-height: 100vh;
    min-height: 100svh;
    flex-direction: column;
}
.home-header-container {
    flex: 1;
    padding: 20px;
    max-width: 1200px;
    margin: auto;
    flex-direction: column;
    align-items: center;
    justify-content: space-around;
}
.home-header-title {
    font-size: 45px;
    font-weight: bold;
    max-width: 800px;
    width: 90%;
    min-width: 300px;
    padding: 20px 0;
    text-align: center;
    font-family: Inter, -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Oxygen, Ubuntu, Cantarell, 'Fira Sans', 'Droid Sans', 'Helvetica Neue', sans-serif;
}
span.primary {
    color: var(--fs-primary-color);
}
.home-header-description {
    max-width: 750px;
    text-align: center;
    width: 88%;
    min-width: 300px;
    color: #2a2a2a;
    padding: 20px 0;
}
.home-header-btns {
    width: fit-content;
    display: flex;
    gap: 11px;
    padding: 20px;
    margin: auto;
}
.home-btn {
    min-height: 45px;
    width: 150px;
    font-size: 14px !important;
    box-shadow: none!important;
}
</style>
