import OverlayLoader from '@/mixins/overlay/OverlayLoader';
import Rights from '@/mixins/user/Rights';
import CommonFunction from '@/mixins/functions/CommonFunction';
import Title from '@/mixins/common/Title';
import GlobalData from '@/mixins/common/GlobalData';
import Zoomer from '@/mixins/common/Zoomer';

const mixins:any[]=[
    OverlayLoader,
    Rights,
    CommonFunction,
    Title,
    GlobalData,
    Zoomer
];

export default mixins;