import OverlayLoader from '@/mixins/overlay/OverlayLoader';
import User from '@/mixins/user/User';
import CommonFunction from '@/mixins/functions/CommonFunction';
import Title from '@/mixins/common/Title';
import GlobalData from '@/mixins/common/GlobalData';
import Zoomer from '@/mixins/common/Zoomer';
import Currency from '@/mixins/common/Currency';
import Airports from '@/mixins/common/Airports';
import Languages from '@/mixins/common/Languages';
import Plans from '@/mixins/common/Plans';

const mixins:any[]=[
    OverlayLoader,
    User,
    CommonFunction,
    Title,
    GlobalData,
    Zoomer,
    Currency,
    Languages,
    Airports,
    Plans
];

export default mixins;