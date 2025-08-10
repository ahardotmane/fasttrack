import OverlayLoader from '@/mixins/overlay/OverlayLoader';
import Rights from '@/mixins/user/Rights';
import CommonFunction from '@/mixins/functions/CommonFunction';
import Title from '@/mixins/common/Title';
import GlobalData from '@/mixins/common/GlobalData';
import Zoomer from '@/mixins/common/Zoomer';
import Currency from '@/mixins/common/Currency';

const mixins:any[]=[
    OverlayLoader,
    Rights,
    CommonFunction,
    Title,
    GlobalData,
    Zoomer,
    Currency
];

export default mixins;