package org.lwjgl.opengl;

import java.nio.ByteBuffer;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.ShortBuffer;
import java.util.Set;
import javax.annotation.Nullable;
import org.lwjgl.PointerBuffer;
import org.lwjgl.system.Checks;
import org.lwjgl.system.JNI;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.system.NativeType;

public class GL11 {
   public static final int GL_ACCUM = 256;
   public static final int GL_LOAD = 257;
   public static final int GL_RETURN = 258;
   public static final int GL_MULT = 259;
   public static final int GL_ADD = 260;
   public static final int GL_NEVER = 512;
   public static final int GL_LESS = 513;
   public static final int GL_EQUAL = 514;
   public static final int GL_LEQUAL = 515;
   public static final int GL_GREATER = 516;
   public static final int GL_NOTEQUAL = 517;
   public static final int GL_GEQUAL = 518;
   public static final int GL_ALWAYS = 519;
   public static final int GL_CURRENT_BIT = 1;
   public static final int GL_POINT_BIT = 2;
   public static final int GL_LINE_BIT = 4;
   public static final int GL_POLYGON_BIT = 8;
   public static final int GL_POLYGON_STIPPLE_BIT = 16;
   public static final int GL_PIXEL_MODE_BIT = 32;
   public static final int GL_LIGHTING_BIT = 64;
   public static final int GL_FOG_BIT = 128;
   public static final int GL_DEPTH_BUFFER_BIT = 256;
   public static final int GL_ACCUM_BUFFER_BIT = 512;
   public static final int GL_STENCIL_BUFFER_BIT = 1024;
   public static final int GL_VIEWPORT_BIT = 2048;
   public static final int GL_TRANSFORM_BIT = 4096;
   public static final int GL_ENABLE_BIT = 8192;
   public static final int GL_COLOR_BUFFER_BIT = 16384;
   public static final int GL_HINT_BIT = 32768;
   public static final int GL_EVAL_BIT = 65536;
   public static final int GL_LIST_BIT = 131072;
   public static final int GL_TEXTURE_BIT = 262144;
   public static final int GL_SCISSOR_BIT = 524288;
   public static final int GL_ALL_ATTRIB_BITS = 1048575;
   public static final int GL_POINTS = 0;
   public static final int GL_LINES = 1;
   public static final int GL_LINE_LOOP = 2;
   public static final int GL_LINE_STRIP = 3;
   public static final int GL_TRIANGLES = 4;
   public static final int GL_TRIANGLE_STRIP = 5;
   public static final int GL_TRIANGLE_FAN = 6;
   public static final int GL_QUADS = 7;
   public static final int GL_QUAD_STRIP = 8;
   public static final int GL_POLYGON = 9;
   public static final int GL_ZERO = 0;
   public static final int GL_ONE = 1;
   public static final int GL_SRC_COLOR = 768;
   public static final int GL_ONE_MINUS_SRC_COLOR = 769;
   public static final int GL_SRC_ALPHA = 770;
   public static final int GL_ONE_MINUS_SRC_ALPHA = 771;
   public static final int GL_DST_ALPHA = 772;
   public static final int GL_ONE_MINUS_DST_ALPHA = 773;
   public static final int GL_DST_COLOR = 774;
   public static final int GL_ONE_MINUS_DST_COLOR = 775;
   public static final int GL_SRC_ALPHA_SATURATE = 776;
   public static final int GL_TRUE = 1;
   public static final int GL_FALSE = 0;
   public static final int GL_CLIP_PLANE0 = 12288;
   public static final int GL_CLIP_PLANE1 = 12289;
   public static final int GL_CLIP_PLANE2 = 12290;
   public static final int GL_CLIP_PLANE3 = 12291;
   public static final int GL_CLIP_PLANE4 = 12292;
   public static final int GL_CLIP_PLANE5 = 12293;
   public static final int GL_BYTE = 5120;
   public static final int GL_UNSIGNED_BYTE = 5121;
   public static final int GL_SHORT = 5122;
   public static final int GL_UNSIGNED_SHORT = 5123;
   public static final int GL_INT = 5124;
   public static final int GL_UNSIGNED_INT = 5125;
   public static final int GL_FLOAT = 5126;
   public static final int GL_2_BYTES = 5127;
   public static final int GL_3_BYTES = 5128;
   public static final int GL_4_BYTES = 5129;
   public static final int GL_DOUBLE = 5130;
   public static final int GL_NONE = 0;
   public static final int GL_FRONT_LEFT = 1024;
   public static final int GL_FRONT_RIGHT = 1025;
   public static final int GL_BACK_LEFT = 1026;
   public static final int GL_BACK_RIGHT = 1027;
   public static final int GL_FRONT = 1028;
   public static final int GL_BACK = 1029;
   public static final int GL_LEFT = 1030;
   public static final int GL_RIGHT = 1031;
   public static final int GL_FRONT_AND_BACK = 1032;
   public static final int GL_AUX0 = 1033;
   public static final int GL_AUX1 = 1034;
   public static final int GL_AUX2 = 1035;
   public static final int GL_AUX3 = 1036;
   public static final int GL_NO_ERROR = 0;
   public static final int GL_INVALID_ENUM = 1280;
   public static final int GL_INVALID_VALUE = 1281;
   public static final int GL_INVALID_OPERATION = 1282;
   public static final int GL_STACK_OVERFLOW = 1283;
   public static final int GL_STACK_UNDERFLOW = 1284;
   public static final int GL_OUT_OF_MEMORY = 1285;
   public static final int GL_2D = 1536;
   public static final int GL_3D = 1537;
   public static final int GL_3D_COLOR = 1538;
   public static final int GL_3D_COLOR_TEXTURE = 1539;
   public static final int GL_4D_COLOR_TEXTURE = 1540;
   public static final int GL_PASS_THROUGH_TOKEN = 1792;
   public static final int GL_POINT_TOKEN = 1793;
   public static final int GL_LINE_TOKEN = 1794;
   public static final int GL_POLYGON_TOKEN = 1795;
   public static final int GL_BITMAP_TOKEN = 1796;
   public static final int GL_DRAW_PIXEL_TOKEN = 1797;
   public static final int GL_COPY_PIXEL_TOKEN = 1798;
   public static final int GL_LINE_RESET_TOKEN = 1799;
   public static final int GL_EXP = 2048;
   public static final int GL_EXP2 = 2049;
   public static final int GL_CW = 2304;
   public static final int GL_CCW = 2305;
   public static final int GL_COEFF = 2560;
   public static final int GL_ORDER = 2561;
   public static final int GL_DOMAIN = 2562;
   public static final int GL_CURRENT_COLOR = 2816;
   public static final int GL_CURRENT_INDEX = 2817;
   public static final int GL_CURRENT_NORMAL = 2818;
   public static final int GL_CURRENT_TEXTURE_COORDS = 2819;
   public static final int GL_CURRENT_RASTER_COLOR = 2820;
   public static final int GL_CURRENT_RASTER_INDEX = 2821;
   public static final int GL_CURRENT_RASTER_TEXTURE_COORDS = 2822;
   public static final int GL_CURRENT_RASTER_POSITION = 2823;
   public static final int GL_CURRENT_RASTER_POSITION_VALID = 2824;
   public static final int GL_CURRENT_RASTER_DISTANCE = 2825;
   public static final int GL_POINT_SMOOTH = 2832;
   public static final int GL_POINT_SIZE = 2833;
   public static final int GL_POINT_SIZE_RANGE = 2834;
   public static final int GL_POINT_SIZE_GRANULARITY = 2835;
   public static final int GL_LINE_SMOOTH = 2848;
   public static final int GL_LINE_WIDTH = 2849;
   public static final int GL_LINE_WIDTH_RANGE = 2850;
   public static final int GL_LINE_WIDTH_GRANULARITY = 2851;
   public static final int GL_LINE_STIPPLE = 2852;
   public static final int GL_LINE_STIPPLE_PATTERN = 2853;
   public static final int GL_LINE_STIPPLE_REPEAT = 2854;
   public static final int GL_LIST_MODE = 2864;
   public static final int GL_MAX_LIST_NESTING = 2865;
   public static final int GL_LIST_BASE = 2866;
   public static final int GL_LIST_INDEX = 2867;
   public static final int GL_POLYGON_MODE = 2880;
   public static final int GL_POLYGON_SMOOTH = 2881;
   public static final int GL_POLYGON_STIPPLE = 2882;
   public static final int GL_EDGE_FLAG = 2883;
   public static final int GL_CULL_FACE = 2884;
   public static final int GL_CULL_FACE_MODE = 2885;
   public static final int GL_FRONT_FACE = 2886;
   public static final int GL_LIGHTING = 2896;
   public static final int GL_LIGHT_MODEL_LOCAL_VIEWER = 2897;
   public static final int GL_LIGHT_MODEL_TWO_SIDE = 2898;
   public static final int GL_LIGHT_MODEL_AMBIENT = 2899;
   public static final int GL_SHADE_MODEL = 2900;
   public static final int GL_COLOR_MATERIAL_FACE = 2901;
   public static final int GL_COLOR_MATERIAL_PARAMETER = 2902;
   public static final int GL_COLOR_MATERIAL = 2903;
   public static final int GL_FOG = 2912;
   public static final int GL_FOG_INDEX = 2913;
   public static final int GL_FOG_DENSITY = 2914;
   public static final int GL_FOG_START = 2915;
   public static final int GL_FOG_END = 2916;
   public static final int GL_FOG_MODE = 2917;
   public static final int GL_FOG_COLOR = 2918;
   public static final int GL_DEPTH_RANGE = 2928;
   public static final int GL_DEPTH_TEST = 2929;
   public static final int GL_DEPTH_WRITEMASK = 2930;
   public static final int GL_DEPTH_CLEAR_VALUE = 2931;
   public static final int GL_DEPTH_FUNC = 2932;
   public static final int GL_ACCUM_CLEAR_VALUE = 2944;
   public static final int GL_STENCIL_TEST = 2960;
   public static final int GL_STENCIL_CLEAR_VALUE = 2961;
   public static final int GL_STENCIL_FUNC = 2962;
   public static final int GL_STENCIL_VALUE_MASK = 2963;
   public static final int GL_STENCIL_FAIL = 2964;
   public static final int GL_STENCIL_PASS_DEPTH_FAIL = 2965;
   public static final int GL_STENCIL_PASS_DEPTH_PASS = 2966;
   public static final int GL_STENCIL_REF = 2967;
   public static final int GL_STENCIL_WRITEMASK = 2968;
   public static final int GL_MATRIX_MODE = 2976;
   public static final int GL_NORMALIZE = 2977;
   public static final int GL_VIEWPORT = 2978;
   public static final int GL_MODELVIEW_STACK_DEPTH = 2979;
   public static final int GL_PROJECTION_STACK_DEPTH = 2980;
   public static final int GL_TEXTURE_STACK_DEPTH = 2981;
   public static final int GL_MODELVIEW_MATRIX = 2982;
   public static final int GL_PROJECTION_MATRIX = 2983;
   public static final int GL_TEXTURE_MATRIX = 2984;
   public static final int GL_ATTRIB_STACK_DEPTH = 2992;
   public static final int GL_CLIENT_ATTRIB_STACK_DEPTH = 2993;
   public static final int GL_ALPHA_TEST = 3008;
   public static final int GL_ALPHA_TEST_FUNC = 3009;
   public static final int GL_ALPHA_TEST_REF = 3010;
   public static final int GL_DITHER = 3024;
   public static final int GL_BLEND_DST = 3040;
   public static final int GL_BLEND_SRC = 3041;
   public static final int GL_BLEND = 3042;
   public static final int GL_LOGIC_OP_MODE = 3056;
   public static final int GL_INDEX_LOGIC_OP = 3057;
   public static final int GL_LOGIC_OP = 3057;
   public static final int GL_COLOR_LOGIC_OP = 3058;
   public static final int GL_AUX_BUFFERS = 3072;
   public static final int GL_DRAW_BUFFER = 3073;
   public static final int GL_READ_BUFFER = 3074;
   public static final int GL_SCISSOR_BOX = 3088;
   public static final int GL_SCISSOR_TEST = 3089;
   public static final int GL_INDEX_CLEAR_VALUE = 3104;
   public static final int GL_INDEX_WRITEMASK = 3105;
   public static final int GL_COLOR_CLEAR_VALUE = 3106;
   public static final int GL_COLOR_WRITEMASK = 3107;
   public static final int GL_INDEX_MODE = 3120;
   public static final int GL_RGBA_MODE = 3121;
   public static final int GL_DOUBLEBUFFER = 3122;
   public static final int GL_STEREO = 3123;
   public static final int GL_RENDER_MODE = 3136;
   public static final int GL_PERSPECTIVE_CORRECTION_HINT = 3152;
   public static final int GL_POINT_SMOOTH_HINT = 3153;
   public static final int GL_LINE_SMOOTH_HINT = 3154;
   public static final int GL_POLYGON_SMOOTH_HINT = 3155;
   public static final int GL_FOG_HINT = 3156;
   public static final int GL_TEXTURE_GEN_S = 3168;
   public static final int GL_TEXTURE_GEN_T = 3169;
   public static final int GL_TEXTURE_GEN_R = 3170;
   public static final int GL_TEXTURE_GEN_Q = 3171;
   public static final int GL_PIXEL_MAP_I_TO_I = 3184;
   public static final int GL_PIXEL_MAP_S_TO_S = 3185;
   public static final int GL_PIXEL_MAP_I_TO_R = 3186;
   public static final int GL_PIXEL_MAP_I_TO_G = 3187;
   public static final int GL_PIXEL_MAP_I_TO_B = 3188;
   public static final int GL_PIXEL_MAP_I_TO_A = 3189;
   public static final int GL_PIXEL_MAP_R_TO_R = 3190;
   public static final int GL_PIXEL_MAP_G_TO_G = 3191;
   public static final int GL_PIXEL_MAP_B_TO_B = 3192;
   public static final int GL_PIXEL_MAP_A_TO_A = 3193;
   public static final int GL_PIXEL_MAP_I_TO_I_SIZE = 3248;
   public static final int GL_PIXEL_MAP_S_TO_S_SIZE = 3249;
   public static final int GL_PIXEL_MAP_I_TO_R_SIZE = 3250;
   public static final int GL_PIXEL_MAP_I_TO_G_SIZE = 3251;
   public static final int GL_PIXEL_MAP_I_TO_B_SIZE = 3252;
   public static final int GL_PIXEL_MAP_I_TO_A_SIZE = 3253;
   public static final int GL_PIXEL_MAP_R_TO_R_SIZE = 3254;
   public static final int GL_PIXEL_MAP_G_TO_G_SIZE = 3255;
   public static final int GL_PIXEL_MAP_B_TO_B_SIZE = 3256;
   public static final int GL_PIXEL_MAP_A_TO_A_SIZE = 3257;
   public static final int GL_UNPACK_SWAP_BYTES = 3312;
   public static final int GL_UNPACK_LSB_FIRST = 3313;
   public static final int GL_UNPACK_ROW_LENGTH = 3314;
   public static final int GL_UNPACK_SKIP_ROWS = 3315;
   public static final int GL_UNPACK_SKIP_PIXELS = 3316;
   public static final int GL_UNPACK_ALIGNMENT = 3317;
   public static final int GL_PACK_SWAP_BYTES = 3328;
   public static final int GL_PACK_LSB_FIRST = 3329;
   public static final int GL_PACK_ROW_LENGTH = 3330;
   public static final int GL_PACK_SKIP_ROWS = 3331;
   public static final int GL_PACK_SKIP_PIXELS = 3332;
   public static final int GL_PACK_ALIGNMENT = 3333;
   public static final int GL_MAP_COLOR = 3344;
   public static final int GL_MAP_STENCIL = 3345;
   public static final int GL_INDEX_SHIFT = 3346;
   public static final int GL_INDEX_OFFSET = 3347;
   public static final int GL_RED_SCALE = 3348;
   public static final int GL_RED_BIAS = 3349;
   public static final int GL_ZOOM_X = 3350;
   public static final int GL_ZOOM_Y = 3351;
   public static final int GL_GREEN_SCALE = 3352;
   public static final int GL_GREEN_BIAS = 3353;
   public static final int GL_BLUE_SCALE = 3354;
   public static final int GL_BLUE_BIAS = 3355;
   public static final int GL_ALPHA_SCALE = 3356;
   public static final int GL_ALPHA_BIAS = 3357;
   public static final int GL_DEPTH_SCALE = 3358;
   public static final int GL_DEPTH_BIAS = 3359;
   public static final int GL_MAX_EVAL_ORDER = 3376;
   public static final int GL_MAX_LIGHTS = 3377;
   public static final int GL_MAX_CLIP_PLANES = 3378;
   public static final int GL_MAX_TEXTURE_SIZE = 3379;
   public static final int GL_MAX_PIXEL_MAP_TABLE = 3380;
   public static final int GL_MAX_ATTRIB_STACK_DEPTH = 3381;
   public static final int GL_MAX_MODELVIEW_STACK_DEPTH = 3382;
   public static final int GL_MAX_NAME_STACK_DEPTH = 3383;
   public static final int GL_MAX_PROJECTION_STACK_DEPTH = 3384;
   public static final int GL_MAX_TEXTURE_STACK_DEPTH = 3385;
   public static final int GL_MAX_VIEWPORT_DIMS = 3386;
   public static final int GL_MAX_CLIENT_ATTRIB_STACK_DEPTH = 3387;
   public static final int GL_SUBPIXEL_BITS = 3408;
   public static final int GL_INDEX_BITS = 3409;
   public static final int GL_RED_BITS = 3410;
   public static final int GL_GREEN_BITS = 3411;
   public static final int GL_BLUE_BITS = 3412;
   public static final int GL_ALPHA_BITS = 3413;
   public static final int GL_DEPTH_BITS = 3414;
   public static final int GL_STENCIL_BITS = 3415;
   public static final int GL_ACCUM_RED_BITS = 3416;
   public static final int GL_ACCUM_GREEN_BITS = 3417;
   public static final int GL_ACCUM_BLUE_BITS = 3418;
   public static final int GL_ACCUM_ALPHA_BITS = 3419;
   public static final int GL_NAME_STACK_DEPTH = 3440;
   public static final int GL_AUTO_NORMAL = 3456;
   public static final int GL_MAP1_COLOR_4 = 3472;
   public static final int GL_MAP1_INDEX = 3473;
   public static final int GL_MAP1_NORMAL = 3474;
   public static final int GL_MAP1_TEXTURE_COORD_1 = 3475;
   public static final int GL_MAP1_TEXTURE_COORD_2 = 3476;
   public static final int GL_MAP1_TEXTURE_COORD_3 = 3477;
   public static final int GL_MAP1_TEXTURE_COORD_4 = 3478;
   public static final int GL_MAP1_VERTEX_3 = 3479;
   public static final int GL_MAP1_VERTEX_4 = 3480;
   public static final int GL_MAP2_COLOR_4 = 3504;
   public static final int GL_MAP2_INDEX = 3505;
   public static final int GL_MAP2_NORMAL = 3506;
   public static final int GL_MAP2_TEXTURE_COORD_1 = 3507;
   public static final int GL_MAP2_TEXTURE_COORD_2 = 3508;
   public static final int GL_MAP2_TEXTURE_COORD_3 = 3509;
   public static final int GL_MAP2_TEXTURE_COORD_4 = 3510;
   public static final int GL_MAP2_VERTEX_3 = 3511;
   public static final int GL_MAP2_VERTEX_4 = 3512;
   public static final int GL_MAP1_GRID_DOMAIN = 3536;
   public static final int GL_MAP1_GRID_SEGMENTS = 3537;
   public static final int GL_MAP2_GRID_DOMAIN = 3538;
   public static final int GL_MAP2_GRID_SEGMENTS = 3539;
   public static final int GL_TEXTURE_1D = 3552;
   public static final int GL_TEXTURE_2D = 3553;
   public static final int GL_FEEDBACK_BUFFER_POINTER = 3568;
   public static final int GL_FEEDBACK_BUFFER_SIZE = 3569;
   public static final int GL_FEEDBACK_BUFFER_TYPE = 3570;
   public static final int GL_SELECTION_BUFFER_POINTER = 3571;
   public static final int GL_SELECTION_BUFFER_SIZE = 3572;
   public static final int GL_TEXTURE_WIDTH = 4096;
   public static final int GL_TEXTURE_HEIGHT = 4097;
   public static final int GL_TEXTURE_INTERNAL_FORMAT = 4099;
   public static final int GL_TEXTURE_COMPONENTS = 4099;
   public static final int GL_TEXTURE_BORDER_COLOR = 4100;
   public static final int GL_TEXTURE_BORDER = 4101;
   public static final int GL_DONT_CARE = 4352;
   public static final int GL_FASTEST = 4353;
   public static final int GL_NICEST = 4354;
   public static final int GL_LIGHT0 = 16384;
   public static final int GL_LIGHT1 = 16385;
   public static final int GL_LIGHT2 = 16386;
   public static final int GL_LIGHT3 = 16387;
   public static final int GL_LIGHT4 = 16388;
   public static final int GL_LIGHT5 = 16389;
   public static final int GL_LIGHT6 = 16390;
   public static final int GL_LIGHT7 = 16391;
   public static final int GL_AMBIENT = 4608;
   public static final int GL_DIFFUSE = 4609;
   public static final int GL_SPECULAR = 4610;
   public static final int GL_POSITION = 4611;
   public static final int GL_SPOT_DIRECTION = 4612;
   public static final int GL_SPOT_EXPONENT = 4613;
   public static final int GL_SPOT_CUTOFF = 4614;
   public static final int GL_CONSTANT_ATTENUATION = 4615;
   public static final int GL_LINEAR_ATTENUATION = 4616;
   public static final int GL_QUADRATIC_ATTENUATION = 4617;
   public static final int GL_COMPILE = 4864;
   public static final int GL_COMPILE_AND_EXECUTE = 4865;
   public static final int GL_CLEAR = 5376;
   public static final int GL_AND = 5377;
   public static final int GL_AND_REVERSE = 5378;
   public static final int GL_COPY = 5379;
   public static final int GL_AND_INVERTED = 5380;
   public static final int GL_NOOP = 5381;
   public static final int GL_XOR = 5382;
   public static final int GL_OR = 5383;
   public static final int GL_NOR = 5384;
   public static final int GL_EQUIV = 5385;
   public static final int GL_INVERT = 5386;
   public static final int GL_OR_REVERSE = 5387;
   public static final int GL_COPY_INVERTED = 5388;
   public static final int GL_OR_INVERTED = 5389;
   public static final int GL_NAND = 5390;
   public static final int GL_SET = 5391;
   public static final int GL_EMISSION = 5632;
   public static final int GL_SHININESS = 5633;
   public static final int GL_AMBIENT_AND_DIFFUSE = 5634;
   public static final int GL_COLOR_INDEXES = 5635;
   public static final int GL_MODELVIEW = 5888;
   public static final int GL_PROJECTION = 5889;
   public static final int GL_TEXTURE = 5890;
   public static final int GL_COLOR = 6144;
   public static final int GL_DEPTH = 6145;
   public static final int GL_STENCIL = 6146;
   public static final int GL_COLOR_INDEX = 6400;
   public static final int GL_STENCIL_INDEX = 6401;
   public static final int GL_DEPTH_COMPONENT = 6402;
   public static final int GL_RED = 6403;
   public static final int GL_GREEN = 6404;
   public static final int GL_BLUE = 6405;
   public static final int GL_ALPHA = 6406;
   public static final int GL_RGB = 6407;
   public static final int GL_RGBA = 6408;
   public static final int GL_LUMINANCE = 6409;
   public static final int GL_LUMINANCE_ALPHA = 6410;
   public static final int GL_BITMAP = 6656;
   public static final int GL_POINT = 6912;
   public static final int GL_LINE = 6913;
   public static final int GL_FILL = 6914;
   public static final int GL_RENDER = 7168;
   public static final int GL_FEEDBACK = 7169;
   public static final int GL_SELECT = 7170;
   public static final int GL_FLAT = 7424;
   public static final int GL_SMOOTH = 7425;
   public static final int GL_KEEP = 7680;
   public static final int GL_REPLACE = 7681;
   public static final int GL_INCR = 7682;
   public static final int GL_DECR = 7683;
   public static final int GL_VENDOR = 7936;
   public static final int GL_RENDERER = 7937;
   public static final int GL_VERSION = 7938;
   public static final int GL_EXTENSIONS = 7939;
   public static final int GL_S = 8192;
   public static final int GL_T = 8193;
   public static final int GL_R = 8194;
   public static final int GL_Q = 8195;
   public static final int GL_MODULATE = 8448;
   public static final int GL_DECAL = 8449;
   public static final int GL_TEXTURE_ENV_MODE = 8704;
   public static final int GL_TEXTURE_ENV_COLOR = 8705;
   public static final int GL_TEXTURE_ENV = 8960;
   public static final int GL_EYE_LINEAR = 9216;
   public static final int GL_OBJECT_LINEAR = 9217;
   public static final int GL_SPHERE_MAP = 9218;
   public static final int GL_TEXTURE_GEN_MODE = 9472;
   public static final int GL_OBJECT_PLANE = 9473;
   public static final int GL_EYE_PLANE = 9474;
   public static final int GL_NEAREST = 9728;
   public static final int GL_LINEAR = 9729;
   public static final int GL_NEAREST_MIPMAP_NEAREST = 9984;
   public static final int GL_LINEAR_MIPMAP_NEAREST = 9985;
   public static final int GL_NEAREST_MIPMAP_LINEAR = 9986;
   public static final int GL_LINEAR_MIPMAP_LINEAR = 9987;
   public static final int GL_TEXTURE_MAG_FILTER = 10240;
   public static final int GL_TEXTURE_MIN_FILTER = 10241;
   public static final int GL_TEXTURE_WRAP_S = 10242;
   public static final int GL_TEXTURE_WRAP_T = 10243;
   public static final int GL_CLAMP = 10496;
   public static final int GL_REPEAT = 10497;
   public static final int GL_CLIENT_PIXEL_STORE_BIT = 1;
   public static final int GL_CLIENT_VERTEX_ARRAY_BIT = 2;
   public static final int GL_CLIENT_ALL_ATTRIB_BITS = -1;
   public static final int GL_POLYGON_OFFSET_FACTOR = 32824;
   public static final int GL_POLYGON_OFFSET_UNITS = 10752;
   public static final int GL_POLYGON_OFFSET_POINT = 10753;
   public static final int GL_POLYGON_OFFSET_LINE = 10754;
   public static final int GL_POLYGON_OFFSET_FILL = 32823;
   public static final int GL_ALPHA4 = 32827;
   public static final int GL_ALPHA8 = 32828;
   public static final int GL_ALPHA12 = 32829;
   public static final int GL_ALPHA16 = 32830;
   public static final int GL_LUMINANCE4 = 32831;
   public static final int GL_LUMINANCE8 = 32832;
   public static final int GL_LUMINANCE12 = 32833;
   public static final int GL_LUMINANCE16 = 32834;
   public static final int GL_LUMINANCE4_ALPHA4 = 32835;
   public static final int GL_LUMINANCE6_ALPHA2 = 32836;
   public static final int GL_LUMINANCE8_ALPHA8 = 32837;
   public static final int GL_LUMINANCE12_ALPHA4 = 32838;
   public static final int GL_LUMINANCE12_ALPHA12 = 32839;
   public static final int GL_LUMINANCE16_ALPHA16 = 32840;
   public static final int GL_INTENSITY = 32841;
   public static final int GL_INTENSITY4 = 32842;
   public static final int GL_INTENSITY8 = 32843;
   public static final int GL_INTENSITY12 = 32844;
   public static final int GL_INTENSITY16 = 32845;
   public static final int GL_R3_G3_B2 = 10768;
   public static final int GL_RGB4 = 32847;
   public static final int GL_RGB5 = 32848;
   public static final int GL_RGB8 = 32849;
   public static final int GL_RGB10 = 32850;
   public static final int GL_RGB12 = 32851;
   public static final int GL_RGB16 = 32852;
   public static final int GL_RGBA2 = 32853;
   public static final int GL_RGBA4 = 32854;
   public static final int GL_RGB5_A1 = 32855;
   public static final int GL_RGBA8 = 32856;
   public static final int GL_RGB10_A2 = 32857;
   public static final int GL_RGBA12 = 32858;
   public static final int GL_RGBA16 = 32859;
   public static final int GL_TEXTURE_RED_SIZE = 32860;
   public static final int GL_TEXTURE_GREEN_SIZE = 32861;
   public static final int GL_TEXTURE_BLUE_SIZE = 32862;
   public static final int GL_TEXTURE_ALPHA_SIZE = 32863;
   public static final int GL_TEXTURE_LUMINANCE_SIZE = 32864;
   public static final int GL_TEXTURE_INTENSITY_SIZE = 32865;
   public static final int GL_PROXY_TEXTURE_1D = 32867;
   public static final int GL_PROXY_TEXTURE_2D = 32868;
   public static final int GL_TEXTURE_PRIORITY = 32870;
   public static final int GL_TEXTURE_RESIDENT = 32871;
   public static final int GL_TEXTURE_BINDING_1D = 32872;
   public static final int GL_TEXTURE_BINDING_2D = 32873;
   public static final int GL_VERTEX_ARRAY = 32884;
   public static final int GL_NORMAL_ARRAY = 32885;
   public static final int GL_COLOR_ARRAY = 32886;
   public static final int GL_INDEX_ARRAY = 32887;
   public static final int GL_TEXTURE_COORD_ARRAY = 32888;
   public static final int GL_EDGE_FLAG_ARRAY = 32889;
   public static final int GL_VERTEX_ARRAY_SIZE = 32890;
   public static final int GL_VERTEX_ARRAY_TYPE = 32891;
   public static final int GL_VERTEX_ARRAY_STRIDE = 32892;
   public static final int GL_NORMAL_ARRAY_TYPE = 32894;
   public static final int GL_NORMAL_ARRAY_STRIDE = 32895;
   public static final int GL_COLOR_ARRAY_SIZE = 32897;
   public static final int GL_COLOR_ARRAY_TYPE = 32898;
   public static final int GL_COLOR_ARRAY_STRIDE = 32899;
   public static final int GL_INDEX_ARRAY_TYPE = 32901;
   public static final int GL_INDEX_ARRAY_STRIDE = 32902;
   public static final int GL_TEXTURE_COORD_ARRAY_SIZE = 32904;
   public static final int GL_TEXTURE_COORD_ARRAY_TYPE = 32905;
   public static final int GL_TEXTURE_COORD_ARRAY_STRIDE = 32906;
   public static final int GL_EDGE_FLAG_ARRAY_STRIDE = 32908;
   public static final int GL_VERTEX_ARRAY_POINTER = 32910;
   public static final int GL_NORMAL_ARRAY_POINTER = 32911;
   public static final int GL_COLOR_ARRAY_POINTER = 32912;
   public static final int GL_INDEX_ARRAY_POINTER = 32913;
   public static final int GL_TEXTURE_COORD_ARRAY_POINTER = 32914;
   public static final int GL_EDGE_FLAG_ARRAY_POINTER = 32915;
   public static final int GL_V2F = 10784;
   public static final int GL_V3F = 10785;
   public static final int GL_C4UB_V2F = 10786;
   public static final int GL_C4UB_V3F = 10787;
   public static final int GL_C3F_V3F = 10788;
   public static final int GL_N3F_V3F = 10789;
   public static final int GL_C4F_N3F_V3F = 10790;
   public static final int GL_T2F_V3F = 10791;
   public static final int GL_T4F_V4F = 10792;
   public static final int GL_T2F_C4UB_V3F = 10793;
   public static final int GL_T2F_C3F_V3F = 10794;
   public static final int GL_T2F_N3F_V3F = 10795;
   public static final int GL_T2F_C4F_N3F_V3F = 10796;
   public static final int GL_T4F_C4F_N3F_V4F = 10797;

   public static void glColorPointer(int var0, boolean var1, int var2, ByteBuffer var3) {
      glColorPointer(var0, var1 ? 5121 : 5120, var2, var3);
   }

   public static void glColorPointer(int var0, int var1, FloatBuffer var2) {
      glColorPointer(var0, 5126, var1, var2);
   }

   public static void glFog(int var0, FloatBuffer var1) {
      glFogfv(var0, var1);
   }

   public static void glFog(int var0, IntBuffer var1) {
      glFogiv(var0, var1);
   }

   public static void glGetBoolean(int var0, ByteBuffer var1) {
      glGetBooleanv(var0, var1);
   }

   public static void glGetDouble(int var0, DoubleBuffer var1) {
      glGetDoublev(var0, var1);
   }

   public static void glGetFloat(int var0, FloatBuffer var1) {
      glGetFloatv(var0, var1);
   }

   public static void glGetInteger(int var0, IntBuffer var1) {
      glGetIntegerv(var0, var1);
   }

   public static void glGetLight(int var0, int var1, FloatBuffer var2) {
      glGetLightfv(var0, var1, var2);
   }

   public static void glGetLight(int var0, int var1, IntBuffer var2) {
      glGetLightiv(var0, var1, var2);
   }

   public static void glGetMap(int var0, int var1, DoubleBuffer var2) {
      glGetMapdv(var0, var1, var2);
   }

   public static void glGetMap(int var0, int var1, FloatBuffer var2) {
      glGetMapfv(var0, var1, var2);
   }

   public static void glGetMap(int var0, int var1, IntBuffer var2) {
      glGetMapiv(var0, var1, var2);
   }

   public static void glGetMaterial(int var0, int var1, FloatBuffer var2) {
      glGetMaterialfv(var0, var1, var2);
   }

   public static void glGetMaterial(int var0, int var1, IntBuffer var2) {
      glGetMaterialiv(var0, var1, var2);
   }

   public static void glGetPixelMap(int var0, FloatBuffer var1) {
      glGetPixelMapfv(var0, var1);
   }

   public static void glGetPixelMapu(int var0, IntBuffer var1) {
      glGetPixelMapuiv(var0, var1);
   }

   public static void glGetPixelMapu(int var0, ShortBuffer var1) {
      glGetPixelMapusv(var0, var1);
   }

   public static void glGetTexEnv(int var0, int var1, FloatBuffer var2) {
      glGetTexEnvfv(var0, var1, var2);
   }

   public static void glGetTexEnv(int var0, int var1, IntBuffer var2) {
      glGetTexEnviv(var0, var1, var2);
   }

   public static void glGetTexGen(int var0, int var1, DoubleBuffer var2) {
      glGetTexGendv(var0, var1, var2);
   }

   public static void glGetTexGen(int var0, int var1, FloatBuffer var2) {
      glGetTexGenfv(var0, var1, var2);
   }

   public static void glGetTexGen(int var0, int var1, IntBuffer var2) {
      glGetTexGeniv(var0, var1, var2);
   }

   public static void glGetTexLevelParameter(int var0, int var1, int var2, FloatBuffer var3) {
      glGetTexLevelParameterfv(var0, var1, var2, var3);
   }

   public static void glGetTexLevelParameter(int var0, int var1, int var2, IntBuffer var3) {
      glGetTexLevelParameteriv(var0, var1, var2, var3);
   }

   public static void glGetTexParameter(int var0, int var1, FloatBuffer var2) {
      glGetTexParameterfv(var0, var1, var2);
   }

   public static void glGetTexParameter(int var0, int var1, IntBuffer var2) {
      glGetTexParameteriv(var0, var1, var2);
   }

   public static void glLight(int var0, int var1, FloatBuffer var2) {
      glLightfv(var0, var1, var2);
   }

   public static void glLight(int var0, int var1, IntBuffer var2) {
      glLightiv(var0, var1, var2);
   }

   public static void glLightModel(int var0, FloatBuffer var1) {
      glLightModelfv(var0, var1);
   }

   public static void glLightModel(int var0, IntBuffer var1) {
      glLightModeliv(var0, var1);
   }

   public static void glLoadMatrix(DoubleBuffer var0) {
      glLoadMatrixd(var0);
   }

   public static void glLoadMatrix(FloatBuffer var0) {
      glLoadMatrixf(var0);
   }

   public static void glMaterial(int var0, int var1, FloatBuffer var2) {
      glMaterialfv(var0, var1, var2);
   }

   public static void glMaterial(int var0, int var1, IntBuffer var2) {
      glMaterialiv(var0, var1, var2);
   }

   public static void glMultMatrix(DoubleBuffer var0) {
      glMultMatrixd(var0);
   }

   public static void glMultMatrix(FloatBuffer var0) {
      glMultMatrixf(var0);
   }

   public static void glNormalPointer(int var0, ByteBuffer var1) {
      glNormalPointer(5120, var0, var1);
   }

   public static void glNormalPointer(int var0, FloatBuffer var1) {
      glNormalPointer(5126, var0, var1);
   }

   public static void glNormalPointer(int var0, IntBuffer var1) {
      glNormalPointer(5124, var0, var1);
   }

   public static void glNormalPointer(int var0, ShortBuffer var1) {
      glNormalPointer(5122, var0, var1);
   }

   public static void glPixelMap(int var0, FloatBuffer var1) {
      glPixelMapfv(var0, var1);
   }

   public static void glPixelMapu(int var0, IntBuffer var1) {
      glPixelMapuiv(var0, var1);
   }

   public static void glPixelMapu(int var0, ShortBuffer var1) {
      glPixelMapusv(var0, var1);
   }

   public static void glTexCoordPointer(int var0, int var1, FloatBuffer var2) {
      glTexCoordPointer(var0, 5126, var1, var2);
   }

   public static void glTexCoordPointer(int var0, int var1, IntBuffer var2) {
      glTexCoordPointer(var0, 5124, var1, var2);
   }

   public static void glTexCoordPointer(int var0, int var1, ShortBuffer var2) {
      glTexCoordPointer(var0, 5122, var1, var2);
   }

   public static void glTexEnv(int var0, int var1, FloatBuffer var2) {
      glTexEnvfv(var0, var1, var2);
   }

   public static void glTexEnv(int var0, int var1, IntBuffer var2) {
      glTexEnviv(var0, var1, var2);
   }

   public static void glTexGen(int var0, int var1, DoubleBuffer var2) {
      glTexGendv(var0, var1, var2);
   }

   public static void glTexGen(int var0, int var1, FloatBuffer var2) {
      glTexGenfv(var0, var1, var2);
   }

   public static void glTexGen(int var0, int var1, IntBuffer var2) {
      glTexGeniv(var0, var1, var2);
   }

   public static void glVertexPointer(int var0, int var1, FloatBuffer var2) {
      glVertexPointer(var0, 5126, var1, var2);
   }

   public static void glVertexPointer(int var0, int var1, IntBuffer var2) {
      glVertexPointer(var0, 5124, var1, var2);
   }

   public static void glVertexPointer(int var0, int var1, ShortBuffer var2) {
      glVertexPointer(var0, 5122, var1, var2);
   }

   protected GL11() {
      throw new UnsupportedOperationException();
   }

   static boolean isAvailable(GLCapabilities var0, Set<String> var1, boolean var2) {
      return (
            var2
               || Checks.checkFunctions(
                  new long[]{
                     var0.glAccum,
                     var0.glAlphaFunc,
                     var0.glAreTexturesResident,
                     var0.glArrayElement,
                     var0.glBegin,
                     var0.glBitmap,
                     var0.glCallList,
                     var0.glCallLists,
                     var0.glClearAccum,
                     var0.glClearIndex,
                     var0.glClipPlane,
                     var0.glColor3b,
                     var0.glColor3s,
                     var0.glColor3i,
                     var0.glColor3f,
                     var0.glColor3d,
                     var0.glColor3ub,
                     var0.glColor3us,
                     var0.glColor3ui,
                     var0.glColor3bv,
                     var0.glColor3sv,
                     var0.glColor3iv,
                     var0.glColor3fv,
                     var0.glColor3dv,
                     var0.glColor3ubv,
                     var0.glColor3usv,
                     var0.glColor3uiv,
                     var0.glColor4b,
                     var0.glColor4s,
                     var0.glColor4i,
                     var0.glColor4f,
                     var0.glColor4d,
                     var0.glColor4ub,
                     var0.glColor4us,
                     var0.glColor4ui,
                     var0.glColor4bv,
                     var0.glColor4sv,
                     var0.glColor4iv,
                     var0.glColor4fv,
                     var0.glColor4dv,
                     var0.glColor4ubv,
                     var0.glColor4usv,
                     var0.glColor4uiv,
                     var0.glColorMaterial,
                     var0.glColorPointer,
                     var0.glCopyPixels,
                     var0.glDeleteLists,
                     var0.glDrawPixels,
                     var0.glEdgeFlag,
                     var0.glEdgeFlagv,
                     var0.glEdgeFlagPointer,
                     var0.glEnd,
                     var0.glEvalCoord1f,
                     var0.glEvalCoord1fv,
                     var0.glEvalCoord1d,
                     var0.glEvalCoord1dv,
                     var0.glEvalCoord2f,
                     var0.glEvalCoord2fv,
                     var0.glEvalCoord2d,
                     var0.glEvalCoord2dv,
                     var0.glEvalMesh1,
                     var0.glEvalMesh2,
                     var0.glEvalPoint1,
                     var0.glEvalPoint2,
                     var0.glFeedbackBuffer,
                     var0.glFogi,
                     var0.glFogiv,
                     var0.glFogf,
                     var0.glFogfv,
                     var0.glGenLists,
                     var0.glGetClipPlane,
                     var0.glGetLightiv,
                     var0.glGetLightfv,
                     var0.glGetMapiv,
                     var0.glGetMapfv,
                     var0.glGetMapdv,
                     var0.glGetMaterialiv,
                     var0.glGetMaterialfv,
                     var0.glGetPixelMapfv,
                     var0.glGetPixelMapusv,
                     var0.glGetPixelMapuiv,
                     var0.glGetPolygonStipple,
                     var0.glGetTexEnviv,
                     var0.glGetTexEnvfv,
                     var0.glGetTexGeniv,
                     var0.glGetTexGenfv,
                     var0.glGetTexGendv,
                     var0.glIndexi,
                     var0.glIndexub,
                     var0.glIndexs,
                     var0.glIndexf,
                     var0.glIndexd,
                     var0.glIndexiv,
                     var0.glIndexubv,
                     var0.glIndexsv,
                     var0.glIndexfv,
                     var0.glIndexdv,
                     var0.glIndexMask,
                     var0.glIndexPointer,
                     var0.glInitNames,
                     var0.glInterleavedArrays,
                     var0.glIsList,
                     var0.glLightModeli,
                     var0.glLightModelf,
                     var0.glLightModeliv,
                     var0.glLightModelfv,
                     var0.glLighti,
                     var0.glLightf,
                     var0.glLightiv,
                     var0.glLightfv,
                     var0.glLineStipple,
                     var0.glListBase,
                     var0.glLoadMatrixf,
                     var0.glLoadMatrixd,
                     var0.glLoadIdentity,
                     var0.glLoadName,
                     var0.glMap1f,
                     var0.glMap1d,
                     var0.glMap2f,
                     var0.glMap2d,
                     var0.glMapGrid1f,
                     var0.glMapGrid1d,
                     var0.glMapGrid2f,
                     var0.glMapGrid2d,
                     var0.glMateriali,
                     var0.glMaterialf,
                     var0.glMaterialiv,
                     var0.glMaterialfv,
                     var0.glMatrixMode,
                     var0.glMultMatrixf,
                     var0.glMultMatrixd,
                     var0.glFrustum,
                     var0.glNewList,
                     var0.glEndList,
                     var0.glNormal3f,
                     var0.glNormal3b,
                     var0.glNormal3s,
                     var0.glNormal3i,
                     var0.glNormal3d,
                     var0.glNormal3fv,
                     var0.glNormal3bv,
                     var0.glNormal3sv,
                     var0.glNormal3iv,
                     var0.glNormal3dv,
                     var0.glNormalPointer,
                     var0.glOrtho,
                     var0.glPassThrough,
                     var0.glPixelMapfv,
                     var0.glPixelMapusv,
                     var0.glPixelMapuiv,
                     var0.glPixelTransferi,
                     var0.glPixelTransferf,
                     var0.glPixelZoom,
                     var0.glPolygonStipple,
                     var0.glPushAttrib,
                     var0.glPushClientAttrib,
                     var0.glPopAttrib,
                     var0.glPopClientAttrib,
                     var0.glPopMatrix,
                     var0.glPopName,
                     var0.glPrioritizeTextures,
                     var0.glPushMatrix,
                     var0.glPushName,
                     var0.glRasterPos2i,
                     var0.glRasterPos2s,
                     var0.glRasterPos2f,
                     var0.glRasterPos2d,
                     var0.glRasterPos2iv,
                     var0.glRasterPos2sv,
                     var0.glRasterPos2fv,
                     var0.glRasterPos2dv,
                     var0.glRasterPos3i,
                     var0.glRasterPos3s,
                     var0.glRasterPos3f,
                     var0.glRasterPos3d,
                     var0.glRasterPos3iv,
                     var0.glRasterPos3sv,
                     var0.glRasterPos3fv,
                     var0.glRasterPos3dv,
                     var0.glRasterPos4i,
                     var0.glRasterPos4s,
                     var0.glRasterPos4f,
                     var0.glRasterPos4d,
                     var0.glRasterPos4iv,
                     var0.glRasterPos4sv,
                     var0.glRasterPos4fv,
                     var0.glRasterPos4dv,
                     var0.glRecti,
                     var0.glRects,
                     var0.glRectf,
                     var0.glRectd,
                     var0.glRectiv,
                     var0.glRectsv,
                     var0.glRectfv,
                     var0.glRectdv,
                     var0.glRenderMode,
                     var0.glRotatef,
                     var0.glRotated,
                     var0.glScalef,
                     var0.glScaled,
                     var0.glSelectBuffer,
                     var0.glShadeModel,
                     var0.glTexCoord1f,
                     var0.glTexCoord1s,
                     var0.glTexCoord1i,
                     var0.glTexCoord1d,
                     var0.glTexCoord1fv,
                     var0.glTexCoord1sv,
                     var0.glTexCoord1iv,
                     var0.glTexCoord1dv,
                     var0.glTexCoord2f,
                     var0.glTexCoord2s,
                     var0.glTexCoord2i,
                     var0.glTexCoord2d,
                     var0.glTexCoord2fv,
                     var0.glTexCoord2sv,
                     var0.glTexCoord2iv,
                     var0.glTexCoord2dv,
                     var0.glTexCoord3f,
                     var0.glTexCoord3s,
                     var0.glTexCoord3i,
                     var0.glTexCoord3d,
                     var0.glTexCoord3fv,
                     var0.glTexCoord3sv,
                     var0.glTexCoord3iv,
                     var0.glTexCoord3dv,
                     var0.glTexCoord4f,
                     var0.glTexCoord4s,
                     var0.glTexCoord4i,
                     var0.glTexCoord4d,
                     var0.glTexCoord4fv,
                     var0.glTexCoord4sv,
                     var0.glTexCoord4iv,
                     var0.glTexCoord4dv,
                     var0.glTexCoordPointer,
                     var0.glTexEnvi,
                     var0.glTexEnviv,
                     var0.glTexEnvf,
                     var0.glTexEnvfv,
                     var0.glTexGeni,
                     var0.glTexGeniv,
                     var0.glTexGenf,
                     var0.glTexGenfv,
                     var0.glTexGend,
                     var0.glTexGendv,
                     var0.glTranslatef,
                     var0.glTranslated,
                     var0.glVertex2f,
                     var0.glVertex2s,
                     var0.glVertex2i,
                     var0.glVertex2d,
                     var0.glVertex2fv,
                     var0.glVertex2sv,
                     var0.glVertex2iv,
                     var0.glVertex2dv,
                     var0.glVertex3f,
                     var0.glVertex3s,
                     var0.glVertex3i,
                     var0.glVertex3d,
                     var0.glVertex3fv,
                     var0.glVertex3sv,
                     var0.glVertex3iv,
                     var0.glVertex3dv,
                     var0.glVertex4f,
                     var0.glVertex4s,
                     var0.glVertex4i,
                     var0.glVertex4d,
                     var0.glVertex4fv,
                     var0.glVertex4sv,
                     var0.glVertex4iv,
                     var0.glVertex4dv,
                     var0.glVertexPointer
                  }
               )
         )
         && Checks.checkFunctions(
            new long[]{
               var0.glEnable,
               var0.glDisable,
               var0.glBindTexture,
               var0.glBlendFunc,
               var0.glClear,
               var0.glClearColor,
               var0.glClearDepth,
               var0.glClearStencil,
               var0.glColorMask,
               var0.glCullFace,
               var0.glDepthFunc,
               var0.glDepthMask,
               var0.glDepthRange,
               var1.contains("GL_NV_vertex_buffer_unified_memory") ? var0.glDisableClientState : -1L,
               var0.glDrawArrays,
               var0.glDrawBuffer,
               var0.glDrawElements,
               var1.contains("GL_NV_vertex_buffer_unified_memory") ? var0.glEnableClientState : -1L,
               var0.glFinish,
               var0.glFlush,
               var0.glFrontFace,
               var0.glGenTextures,
               var0.glDeleteTextures,
               var0.glGetBooleanv,
               var0.glGetFloatv,
               var0.glGetIntegerv,
               var0.glGetDoublev,
               var0.glGetError,
               var0.glGetPointerv,
               var0.glGetString,
               var0.glGetTexImage,
               var0.glGetTexLevelParameteriv,
               var0.glGetTexLevelParameterfv,
               var0.glGetTexParameteriv,
               var0.glGetTexParameterfv,
               var0.glHint,
               var0.glIsEnabled,
               var0.glIsTexture,
               var0.glLineWidth,
               var0.glLogicOp,
               var0.glPixelStorei,
               var0.glPixelStoref,
               var0.glPointSize,
               var0.glPolygonMode,
               var0.glPolygonOffset,
               var0.glReadBuffer,
               var0.glReadPixels,
               var0.glScissor,
               var0.glStencilFunc,
               var0.glStencilMask,
               var0.glStencilOp,
               var0.glTexImage1D,
               var0.glTexImage2D,
               var0.glCopyTexImage1D,
               var0.glCopyTexImage2D,
               var0.glCopyTexSubImage1D,
               var0.glCopyTexSubImage2D,
               var0.glTexParameteri,
               var0.glTexParameteriv,
               var0.glTexParameterf,
               var0.glTexParameterfv,
               var0.glTexSubImage1D,
               var0.glTexSubImage2D,
               var0.glViewport
            }
         );
   }

   public static void glEnable(@NativeType("GLenum") int var0) {
      GL11C.glEnable(var0);
   }

   public static void glDisable(@NativeType("GLenum") int var0) {
      GL11C.glDisable(var0);
   }

   public static native void glAccum(@NativeType("GLenum") int var0, @NativeType("GLfloat") float var1);

   public static native void glAlphaFunc(@NativeType("GLenum") int var0, @NativeType("GLfloat") float var1);

   public static native boolean nglAreTexturesResident(int var0, long var1, long var3);

   @NativeType("GLboolean")
   public static boolean glAreTexturesResident(@NativeType("GLuint const *") IntBuffer var0, @NativeType("GLboolean *") ByteBuffer var1) {
      if (Checks.CHECKS) {
         Checks.check(var1, var0.remaining());
      }

      return nglAreTexturesResident(var0.remaining(), MemoryUtil.memAddress(var0), MemoryUtil.memAddress(var1));
   }

   @NativeType("GLboolean")
   public static boolean glAreTexturesResident(@NativeType("GLuint const *") int var0, @NativeType("GLboolean *") ByteBuffer var1) {
      if (Checks.CHECKS) {
         Checks.check(var1, 1);
      }

      MemoryStack var2 = MemoryStack.stackGet();
      int var3 = var2.getPointer();

      try {
         IntBuffer var4 = var2.ints(var0);
         return nglAreTexturesResident(1, MemoryUtil.memAddress(var4), MemoryUtil.memAddress(var1));
      } finally {
         var2.setPointer(var3);
      }
   }

   public static native void glArrayElement(@NativeType("GLint") int var0);

   public static native void glBegin(@NativeType("GLenum") int var0);

   public static void glBindTexture(@NativeType("GLenum") int var0, @NativeType("GLuint") int var1) {
      GL11C.glBindTexture(var0, var1);
   }

   public static native void nglBitmap(int var0, int var1, float var2, float var3, float var4, float var5, long var6);

   public static void glBitmap(
      @NativeType("GLsizei") int var0,
      @NativeType("GLsizei") int var1,
      @NativeType("GLfloat") float var2,
      @NativeType("GLfloat") float var3,
      @NativeType("GLfloat") float var4,
      @NativeType("GLfloat") float var5,
      @Nullable @NativeType("GLubyte const *") ByteBuffer var6
   ) {
      if (Checks.CHECKS) {
         Checks.checkSafe(var6, (var0 + 7 >> 3) * var1);
      }

      nglBitmap(var0, var1, var2, var3, var4, var5, MemoryUtil.memAddressSafe(var6));
   }

   public static void glBitmap(
      @NativeType("GLsizei") int var0,
      @NativeType("GLsizei") int var1,
      @NativeType("GLfloat") float var2,
      @NativeType("GLfloat") float var3,
      @NativeType("GLfloat") float var4,
      @NativeType("GLfloat") float var5,
      @Nullable @NativeType("GLubyte const *") long var6
   ) {
      nglBitmap(var0, var1, var2, var3, var4, var5, var6);
   }

   public static void glBlendFunc(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1) {
      GL11C.glBlendFunc(var0, var1);
   }

   public static native void glCallList(@NativeType("GLuint") int var0);

   public static native void nglCallLists(int var0, int var1, long var2);

   public static void glCallLists(@NativeType("GLenum") int var0, @NativeType("void const *") ByteBuffer var1) {
      nglCallLists(var1.remaining() / GLChecks.typeToBytes(var0), var0, MemoryUtil.memAddress(var1));
   }

   public static void glCallLists(@NativeType("void const *") ByteBuffer var0) {
      nglCallLists(var0.remaining(), 5121, MemoryUtil.memAddress(var0));
   }

   public static void glCallLists(@NativeType("void const *") ShortBuffer var0) {
      nglCallLists(var0.remaining(), 5123, MemoryUtil.memAddress(var0));
   }

   public static void glCallLists(@NativeType("void const *") IntBuffer var0) {
      nglCallLists(var0.remaining(), 5125, MemoryUtil.memAddress(var0));
   }

   public static void glClear(@NativeType("GLbitfield") int var0) {
      GL11C.glClear(var0);
   }

   public static native void glClearAccum(
      @NativeType("GLfloat") float var0, @NativeType("GLfloat") float var1, @NativeType("GLfloat") float var2, @NativeType("GLfloat") float var3
   );

   public static void glClearColor(
      @NativeType("GLfloat") float var0, @NativeType("GLfloat") float var1, @NativeType("GLfloat") float var2, @NativeType("GLfloat") float var3
   ) {
      GL11C.glClearColor(var0, var1, var2, var3);
   }

   public static void glClearDepth(@NativeType("GLdouble") double var0) {
      GL11C.glClearDepth(var0);
   }

   public static native void glClearIndex(@NativeType("GLfloat") float var0);

   public static void glClearStencil(@NativeType("GLint") int var0) {
      GL11C.glClearStencil(var0);
   }

   public static native void nglClipPlane(int var0, long var1);

   public static void glClipPlane(@NativeType("GLenum") int var0, @NativeType("GLdouble const *") DoubleBuffer var1) {
      if (Checks.CHECKS) {
         Checks.check(var1, 4);
      }

      nglClipPlane(var0, MemoryUtil.memAddress(var1));
   }

   public static native void glColor3b(@NativeType("GLbyte") byte var0, @NativeType("GLbyte") byte var1, @NativeType("GLbyte") byte var2);

   public static native void glColor3s(@NativeType("GLshort") short var0, @NativeType("GLshort") short var1, @NativeType("GLshort") short var2);

   public static native void glColor3i(@NativeType("GLint") int var0, @NativeType("GLint") int var1, @NativeType("GLint") int var2);

   public static native void glColor3f(@NativeType("GLfloat") float var0, @NativeType("GLfloat") float var1, @NativeType("GLfloat") float var2);

   public static native void glColor3d(@NativeType("GLdouble") double var0, @NativeType("GLdouble") double var2, @NativeType("GLdouble") double var4);

   public static native void glColor3ub(@NativeType("GLubyte") byte var0, @NativeType("GLubyte") byte var1, @NativeType("GLubyte") byte var2);

   public static native void glColor3us(@NativeType("GLushort") short var0, @NativeType("GLushort") short var1, @NativeType("GLushort") short var2);

   public static native void glColor3ui(@NativeType("GLint") int var0, @NativeType("GLint") int var1, @NativeType("GLint") int var2);

   public static native void nglColor3bv(long var0);

   public static void glColor3bv(@NativeType("GLbyte const *") ByteBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 3);
      }

      nglColor3bv(MemoryUtil.memAddress(var0));
   }

   public static native void nglColor3sv(long var0);

   public static void glColor3sv(@NativeType("GLshort const *") ShortBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 3);
      }

      nglColor3sv(MemoryUtil.memAddress(var0));
   }

   public static native void nglColor3iv(long var0);

   public static void glColor3iv(@NativeType("GLint const *") IntBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 3);
      }

      nglColor3iv(MemoryUtil.memAddress(var0));
   }

   public static native void nglColor3fv(long var0);

   public static void glColor3fv(@NativeType("GLfloat const *") FloatBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 3);
      }

      nglColor3fv(MemoryUtil.memAddress(var0));
   }

   public static native void nglColor3dv(long var0);

   public static void glColor3dv(@NativeType("GLdouble const *") DoubleBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 3);
      }

      nglColor3dv(MemoryUtil.memAddress(var0));
   }

   public static native void nglColor3ubv(long var0);

   public static void glColor3ubv(@NativeType("GLubyte const *") ByteBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 3);
      }

      nglColor3ubv(MemoryUtil.memAddress(var0));
   }

   public static native void nglColor3usv(long var0);

   public static void glColor3usv(@NativeType("GLushort const *") ShortBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 3);
      }

      nglColor3usv(MemoryUtil.memAddress(var0));
   }

   public static native void nglColor3uiv(long var0);

   public static void glColor3uiv(@NativeType("GLuint const *") IntBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 3);
      }

      nglColor3uiv(MemoryUtil.memAddress(var0));
   }

   public static native void glColor4b(
      @NativeType("GLbyte") byte var0, @NativeType("GLbyte") byte var1, @NativeType("GLbyte") byte var2, @NativeType("GLbyte") byte var3
   );

   public static native void glColor4s(
      @NativeType("GLshort") short var0, @NativeType("GLshort") short var1, @NativeType("GLshort") short var2, @NativeType("GLshort") short var3
   );

   public static native void glColor4i(
      @NativeType("GLint") int var0, @NativeType("GLint") int var1, @NativeType("GLint") int var2, @NativeType("GLint") int var3
   );

   public static native void glColor4f(
      @NativeType("GLfloat") float var0, @NativeType("GLfloat") float var1, @NativeType("GLfloat") float var2, @NativeType("GLfloat") float var3
   );

   public static native void glColor4d(
      @NativeType("GLdouble") double var0, @NativeType("GLdouble") double var2, @NativeType("GLdouble") double var4, @NativeType("GLdouble") double var6
   );

   public static native void glColor4ub(
      @NativeType("GLubyte") byte var0, @NativeType("GLubyte") byte var1, @NativeType("GLubyte") byte var2, @NativeType("GLubyte") byte var3
   );

   public static native void glColor4us(
      @NativeType("GLushort") short var0, @NativeType("GLushort") short var1, @NativeType("GLushort") short var2, @NativeType("GLushort") short var3
   );

   public static native void glColor4ui(
      @NativeType("GLint") int var0, @NativeType("GLint") int var1, @NativeType("GLint") int var2, @NativeType("GLint") int var3
   );

   public static native void nglColor4bv(long var0);

   public static void glColor4bv(@NativeType("GLbyte const *") ByteBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 4);
      }

      nglColor4bv(MemoryUtil.memAddress(var0));
   }

   public static native void nglColor4sv(long var0);

   public static void glColor4sv(@NativeType("GLshort const *") ShortBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 4);
      }

      nglColor4sv(MemoryUtil.memAddress(var0));
   }

   public static native void nglColor4iv(long var0);

   public static void glColor4iv(@NativeType("GLint const *") IntBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 4);
      }

      nglColor4iv(MemoryUtil.memAddress(var0));
   }

   public static native void nglColor4fv(long var0);

   public static void glColor4fv(@NativeType("GLfloat const *") FloatBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 4);
      }

      nglColor4fv(MemoryUtil.memAddress(var0));
   }

   public static native void nglColor4dv(long var0);

   public static void glColor4dv(@NativeType("GLdouble const *") DoubleBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 4);
      }

      nglColor4dv(MemoryUtil.memAddress(var0));
   }

   public static native void nglColor4ubv(long var0);

   public static void glColor4ubv(@NativeType("GLubyte const *") ByteBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 4);
      }

      nglColor4ubv(MemoryUtil.memAddress(var0));
   }

   public static native void nglColor4usv(long var0);

   public static void glColor4usv(@NativeType("GLushort const *") ShortBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 4);
      }

      nglColor4usv(MemoryUtil.memAddress(var0));
   }

   public static native void nglColor4uiv(long var0);

   public static void glColor4uiv(@NativeType("GLuint const *") IntBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 4);
      }

      nglColor4uiv(MemoryUtil.memAddress(var0));
   }

   public static void glColorMask(
      @NativeType("GLboolean") boolean var0,
      @NativeType("GLboolean") boolean var1,
      @NativeType("GLboolean") boolean var2,
      @NativeType("GLboolean") boolean var3
   ) {
      GL11C.glColorMask(var0, var1, var2, var3);
   }

   public static native void glColorMaterial(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1);

   public static native void nglColorPointer(int var0, int var1, int var2, long var3);

   public static void glColorPointer(
      @NativeType("GLint") int var0, @NativeType("GLenum") int var1, @NativeType("GLsizei") int var2, @NativeType("void const *") ByteBuffer var3
   ) {
      nglColorPointer(var0, var1, var2, MemoryUtil.memAddress(var3));
   }

   public static void glColorPointer(
      @NativeType("GLint") int var0, @NativeType("GLenum") int var1, @NativeType("GLsizei") int var2, @NativeType("void const *") long var3
   ) {
      nglColorPointer(var0, var1, var2, var3);
   }

   public static void glColorPointer(
      @NativeType("GLint") int var0, @NativeType("GLenum") int var1, @NativeType("GLsizei") int var2, @NativeType("void const *") ShortBuffer var3
   ) {
      nglColorPointer(var0, var1, var2, MemoryUtil.memAddress(var3));
   }

   public static void glColorPointer(
      @NativeType("GLint") int var0, @NativeType("GLenum") int var1, @NativeType("GLsizei") int var2, @NativeType("void const *") IntBuffer var3
   ) {
      nglColorPointer(var0, var1, var2, MemoryUtil.memAddress(var3));
   }

   public static void glColorPointer(
      @NativeType("GLint") int var0, @NativeType("GLenum") int var1, @NativeType("GLsizei") int var2, @NativeType("void const *") FloatBuffer var3
   ) {
      nglColorPointer(var0, var1, var2, MemoryUtil.memAddress(var3));
   }

   public static native void glCopyPixels(
      @NativeType("GLint") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLsizei") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLenum") int var4
   );

   public static void glCullFace(@NativeType("GLenum") int var0) {
      GL11C.glCullFace(var0);
   }

   public static native void glDeleteLists(@NativeType("GLuint") int var0, @NativeType("GLsizei") int var1);

   public static void glDepthFunc(@NativeType("GLenum") int var0) {
      GL11C.glDepthFunc(var0);
   }

   public static void glDepthMask(@NativeType("GLboolean") boolean var0) {
      GL11C.glDepthMask(var0);
   }

   public static void glDepthRange(@NativeType("GLdouble") double var0, @NativeType("GLdouble") double var2) {
      GL11C.glDepthRange(var0, var2);
   }

   public static native void glDisableClientState(@NativeType("GLenum") int var0);

   public static void glDrawArrays(@NativeType("GLenum") int var0, @NativeType("GLint") int var1, @NativeType("GLsizei") int var2) {
      GL11C.glDrawArrays(var0, var1, var2);
   }

   public static void glDrawBuffer(@NativeType("GLenum") int var0) {
      GL11C.glDrawBuffer(var0);
   }

   public static void nglDrawElements(int var0, int var1, int var2, long var3) {
      GL11C.nglDrawElements(var0, var1, var2, var3);
   }

   public static void glDrawElements(
      @NativeType("GLenum") int var0, @NativeType("GLsizei") int var1, @NativeType("GLenum") int var2, @NativeType("void const *") long var3
   ) {
      GL11C.glDrawElements(var0, var1, var2, var3);
   }

   public static void glDrawElements(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("void const *") ByteBuffer var2) {
      GL11C.glDrawElements(var0, var1, var2);
   }

   public static void glDrawElements(@NativeType("GLenum") int var0, @NativeType("void const *") ByteBuffer var1) {
      GL11C.glDrawElements(var0, var1);
   }

   public static void glDrawElements(@NativeType("GLenum") int var0, @NativeType("void const *") ShortBuffer var1) {
      GL11C.glDrawElements(var0, var1);
   }

   public static void glDrawElements(@NativeType("GLenum") int var0, @NativeType("void const *") IntBuffer var1) {
      GL11C.glDrawElements(var0, var1);
   }

   public static native void nglDrawPixels(int var0, int var1, int var2, int var3, long var4);

   public static void glDrawPixels(
      @NativeType("GLsizei") int var0,
      @NativeType("GLsizei") int var1,
      @NativeType("GLenum") int var2,
      @NativeType("GLenum") int var3,
      @NativeType("void const *") ByteBuffer var4
   ) {
      nglDrawPixels(var0, var1, var2, var3, MemoryUtil.memAddress(var4));
   }

   public static void glDrawPixels(
      @NativeType("GLsizei") int var0,
      @NativeType("GLsizei") int var1,
      @NativeType("GLenum") int var2,
      @NativeType("GLenum") int var3,
      @NativeType("void const *") long var4
   ) {
      nglDrawPixels(var0, var1, var2, var3, var4);
   }

   public static void glDrawPixels(
      @NativeType("GLsizei") int var0,
      @NativeType("GLsizei") int var1,
      @NativeType("GLenum") int var2,
      @NativeType("GLenum") int var3,
      @NativeType("void const *") ShortBuffer var4
   ) {
      nglDrawPixels(var0, var1, var2, var3, MemoryUtil.memAddress(var4));
   }

   public static void glDrawPixels(
      @NativeType("GLsizei") int var0,
      @NativeType("GLsizei") int var1,
      @NativeType("GLenum") int var2,
      @NativeType("GLenum") int var3,
      @NativeType("void const *") IntBuffer var4
   ) {
      nglDrawPixels(var0, var1, var2, var3, MemoryUtil.memAddress(var4));
   }

   public static void glDrawPixels(
      @NativeType("GLsizei") int var0,
      @NativeType("GLsizei") int var1,
      @NativeType("GLenum") int var2,
      @NativeType("GLenum") int var3,
      @NativeType("void const *") FloatBuffer var4
   ) {
      nglDrawPixels(var0, var1, var2, var3, MemoryUtil.memAddress(var4));
   }

   public static native void glEdgeFlag(@NativeType("GLboolean") boolean var0);

   public static native void nglEdgeFlagv(long var0);

   public static void glEdgeFlagv(@NativeType("GLboolean const *") ByteBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 1);
      }

      nglEdgeFlagv(MemoryUtil.memAddress(var0));
   }

   public static native void nglEdgeFlagPointer(int var0, long var1);

   public static void glEdgeFlagPointer(@NativeType("GLsizei") int var0, @NativeType("GLboolean const *") ByteBuffer var1) {
      nglEdgeFlagPointer(var0, MemoryUtil.memAddress(var1));
   }

   public static void glEdgeFlagPointer(@NativeType("GLsizei") int var0, @NativeType("GLboolean const *") long var1) {
      nglEdgeFlagPointer(var0, var1);
   }

   public static native void glEnableClientState(@NativeType("GLenum") int var0);

   public static native void glEnd();

   public static native void glEvalCoord1f(@NativeType("GLfloat") float var0);

   public static native void nglEvalCoord1fv(long var0);

   public static void glEvalCoord1fv(@NativeType("GLfloat const *") FloatBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 1);
      }

      nglEvalCoord1fv(MemoryUtil.memAddress(var0));
   }

   public static native void glEvalCoord1d(@NativeType("GLdouble") double var0);

   public static native void nglEvalCoord1dv(long var0);

   public static void glEvalCoord1dv(@NativeType("GLdouble const *") DoubleBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 1);
      }

      nglEvalCoord1dv(MemoryUtil.memAddress(var0));
   }

   public static native void glEvalCoord2f(@NativeType("GLfloat") float var0, @NativeType("GLfloat") float var1);

   public static native void nglEvalCoord2fv(long var0);

   public static void glEvalCoord2fv(@NativeType("GLfloat const *") FloatBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 2);
      }

      nglEvalCoord2fv(MemoryUtil.memAddress(var0));
   }

   public static native void glEvalCoord2d(@NativeType("GLdouble") double var0, @NativeType("GLdouble") double var2);

   public static native void nglEvalCoord2dv(long var0);

   public static void glEvalCoord2dv(@NativeType("GLdouble const *") DoubleBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 2);
      }

      nglEvalCoord2dv(MemoryUtil.memAddress(var0));
   }

   public static native void glEvalMesh1(@NativeType("GLenum") int var0, @NativeType("GLint") int var1, @NativeType("GLint") int var2);

   public static native void glEvalMesh2(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLint") int var3,
      @NativeType("GLint") int var4
   );

   public static native void glEvalPoint1(@NativeType("GLint") int var0);

   public static native void glEvalPoint2(@NativeType("GLint") int var0, @NativeType("GLint") int var1);

   public static native void nglFeedbackBuffer(int var0, int var1, long var2);

   public static void glFeedbackBuffer(@NativeType("GLenum") int var0, @NativeType("GLfloat *") FloatBuffer var1) {
      nglFeedbackBuffer(var1.remaining(), var0, MemoryUtil.memAddress(var1));
   }

   public static void glFinish() {
      GL11C.glFinish();
   }

   public static void glFlush() {
      GL11C.glFlush();
   }

   public static native void glFogi(@NativeType("GLenum") int var0, @NativeType("GLint") int var1);

   public static native void nglFogiv(int var0, long var1);

   public static void glFogiv(@NativeType("GLenum") int var0, @NativeType("GLint const *") IntBuffer var1) {
      if (Checks.CHECKS) {
         Checks.check(var1, 1);
      }

      nglFogiv(var0, MemoryUtil.memAddress(var1));
   }

   public static native void glFogf(@NativeType("GLenum") int var0, @NativeType("GLfloat") float var1);

   public static native void nglFogfv(int var0, long var1);

   public static void glFogfv(@NativeType("GLenum") int var0, @NativeType("GLfloat const *") FloatBuffer var1) {
      if (Checks.CHECKS) {
         Checks.check(var1, 1);
      }

      nglFogfv(var0, MemoryUtil.memAddress(var1));
   }

   public static void glFrontFace(@NativeType("GLenum") int var0) {
      GL11C.glFrontFace(var0);
   }

   @NativeType("GLuint")
   public static native int glGenLists(@NativeType("GLsizei") int var0);

   public static void nglGenTextures(int var0, long var1) {
      GL11C.nglGenTextures(var0, var1);
   }

   public static void glGenTextures(@NativeType("GLuint *") IntBuffer var0) {
      GL11C.glGenTextures(var0);
   }

   @NativeType("void")
   public static int glGenTextures() {
      return GL11C.glGenTextures();
   }

   public static void nglDeleteTextures(int var0, long var1) {
      GL11C.nglDeleteTextures(var0, var1);
   }

   public static void glDeleteTextures(@NativeType("GLuint const *") IntBuffer var0) {
      GL11C.glDeleteTextures(var0);
   }

   public static void glDeleteTextures(@NativeType("GLuint const *") int var0) {
      GL11C.glDeleteTextures(var0);
   }

   public static native void nglGetClipPlane(int var0, long var1);

   public static void glGetClipPlane(@NativeType("GLenum") int var0, @NativeType("GLdouble *") DoubleBuffer var1) {
      if (Checks.CHECKS) {
         Checks.check(var1, 4);
      }

      nglGetClipPlane(var0, MemoryUtil.memAddress(var1));
   }

   public static void nglGetBooleanv(int var0, long var1) {
      GL11C.nglGetBooleanv(var0, var1);
   }

   public static void glGetBooleanv(@NativeType("GLenum") int var0, @NativeType("GLboolean *") ByteBuffer var1) {
      GL11C.glGetBooleanv(var0, var1);
   }

   @NativeType("void")
   public static boolean glGetBoolean(@NativeType("GLenum") int var0) {
      return GL11C.glGetBoolean(var0);
   }

   public static void nglGetFloatv(int var0, long var1) {
      GL11C.nglGetFloatv(var0, var1);
   }

   public static void glGetFloatv(@NativeType("GLenum") int var0, @NativeType("GLfloat *") FloatBuffer var1) {
      GL11C.glGetFloatv(var0, var1);
   }

   @NativeType("void")
   public static float glGetFloat(@NativeType("GLenum") int var0) {
      return GL11C.glGetFloat(var0);
   }

   public static void nglGetIntegerv(int var0, long var1) {
      GL11C.nglGetIntegerv(var0, var1);
   }

   public static void glGetIntegerv(@NativeType("GLenum") int var0, @NativeType("GLint *") IntBuffer var1) {
      GL11C.glGetIntegerv(var0, var1);
   }

   @NativeType("void")
   public static int glGetInteger(@NativeType("GLenum") int var0) {
      return GL11C.glGetInteger(var0);
   }

   public static void nglGetDoublev(int var0, long var1) {
      GL11C.nglGetDoublev(var0, var1);
   }

   public static void glGetDoublev(@NativeType("GLenum") int var0, @NativeType("GLdouble *") DoubleBuffer var1) {
      GL11C.glGetDoublev(var0, var1);
   }

   @NativeType("void")
   public static double glGetDouble(@NativeType("GLenum") int var0) {
      return GL11C.glGetDouble(var0);
   }

   @NativeType("GLenum")
   public static int glGetError() {
      return GL11C.glGetError();
   }

   public static native void nglGetLightiv(int var0, int var1, long var2);

   public static void glGetLightiv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLint *") IntBuffer var2) {
      if (Checks.CHECKS) {
         Checks.check(var2, 4);
      }

      nglGetLightiv(var0, var1, MemoryUtil.memAddress(var2));
   }

   @NativeType("void")
   public static int glGetLighti(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1) {
      MemoryStack var2 = MemoryStack.stackGet();
      int var3 = var2.getPointer();

      try {
         IntBuffer var4 = var2.callocInt(1);
         nglGetLightiv(var0, var1, MemoryUtil.memAddress(var4));
         return var4.get(0);
      } finally {
         var2.setPointer(var3);
      }
   }

   public static native void nglGetLightfv(int var0, int var1, long var2);

   public static void glGetLightfv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLfloat *") FloatBuffer var2) {
      if (Checks.CHECKS) {
         Checks.check(var2, 4);
      }

      nglGetLightfv(var0, var1, MemoryUtil.memAddress(var2));
   }

   @NativeType("void")
   public static float glGetLightf(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1) {
      MemoryStack var2 = MemoryStack.stackGet();
      int var3 = var2.getPointer();

      try {
         FloatBuffer var4 = var2.callocFloat(1);
         nglGetLightfv(var0, var1, MemoryUtil.memAddress(var4));
         return var4.get(0);
      } finally {
         var2.setPointer(var3);
      }
   }

   public static native void nglGetMapiv(int var0, int var1, long var2);

   public static void glGetMapiv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLint *") IntBuffer var2) {
      if (Checks.CHECKS) {
         Checks.check(var2, 4);
      }

      nglGetMapiv(var0, var1, MemoryUtil.memAddress(var2));
   }

   @NativeType("void")
   public static int glGetMapi(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1) {
      MemoryStack var2 = MemoryStack.stackGet();
      int var3 = var2.getPointer();

      try {
         IntBuffer var4 = var2.callocInt(1);
         nglGetMapiv(var0, var1, MemoryUtil.memAddress(var4));
         return var4.get(0);
      } finally {
         var2.setPointer(var3);
      }
   }

   public static native void nglGetMapfv(int var0, int var1, long var2);

   public static void glGetMapfv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLfloat *") FloatBuffer var2) {
      if (Checks.CHECKS) {
         Checks.check(var2, 4);
      }

      nglGetMapfv(var0, var1, MemoryUtil.memAddress(var2));
   }

   @NativeType("void")
   public static float glGetMapf(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1) {
      MemoryStack var2 = MemoryStack.stackGet();
      int var3 = var2.getPointer();

      try {
         FloatBuffer var4 = var2.callocFloat(1);
         nglGetMapfv(var0, var1, MemoryUtil.memAddress(var4));
         return var4.get(0);
      } finally {
         var2.setPointer(var3);
      }
   }

   public static native void nglGetMapdv(int var0, int var1, long var2);

   public static void glGetMapdv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLdouble *") DoubleBuffer var2) {
      if (Checks.CHECKS) {
         Checks.check(var2, 4);
      }

      nglGetMapdv(var0, var1, MemoryUtil.memAddress(var2));
   }

   @NativeType("void")
   public static double glGetMapd(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1) {
      MemoryStack var2 = MemoryStack.stackGet();
      int var3 = var2.getPointer();

      try {
         DoubleBuffer var4 = var2.callocDouble(1);
         nglGetMapdv(var0, var1, MemoryUtil.memAddress(var4));
         return var4.get(0);
      } finally {
         var2.setPointer(var3);
      }
   }

   public static native void nglGetMaterialiv(int var0, int var1, long var2);

   public static void glGetMaterialiv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLint *") IntBuffer var2) {
      if (Checks.CHECKS) {
         Checks.check(var2, 1);
      }

      nglGetMaterialiv(var0, var1, MemoryUtil.memAddress(var2));
   }

   public static native void nglGetMaterialfv(int var0, int var1, long var2);

   public static void glGetMaterialfv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLfloat *") FloatBuffer var2) {
      if (Checks.CHECKS) {
         Checks.check(var2, 1);
      }

      nglGetMaterialfv(var0, var1, MemoryUtil.memAddress(var2));
   }

   public static native void nglGetPixelMapfv(int var0, long var1);

   public static void glGetPixelMapfv(@NativeType("GLenum") int var0, @NativeType("GLfloat *") FloatBuffer var1) {
      if (Checks.CHECKS) {
         Checks.check(var1, 32);
      }

      nglGetPixelMapfv(var0, MemoryUtil.memAddress(var1));
   }

   public static void glGetPixelMapfv(@NativeType("GLenum") int var0, @NativeType("GLfloat *") long var1) {
      nglGetPixelMapfv(var0, var1);
   }

   public static native void nglGetPixelMapusv(int var0, long var1);

   public static void glGetPixelMapusv(@NativeType("GLenum") int var0, @NativeType("GLushort *") ShortBuffer var1) {
      if (Checks.CHECKS) {
         Checks.check(var1, 32);
      }

      nglGetPixelMapusv(var0, MemoryUtil.memAddress(var1));
   }

   public static void glGetPixelMapusv(@NativeType("GLenum") int var0, @NativeType("GLushort *") long var1) {
      nglGetPixelMapusv(var0, var1);
   }

   public static native void nglGetPixelMapuiv(int var0, long var1);

   public static void glGetPixelMapuiv(@NativeType("GLenum") int var0, @NativeType("GLuint *") IntBuffer var1) {
      if (Checks.CHECKS) {
         Checks.check(var1, 32);
      }

      nglGetPixelMapuiv(var0, MemoryUtil.memAddress(var1));
   }

   public static void glGetPixelMapuiv(@NativeType("GLenum") int var0, @NativeType("GLuint *") long var1) {
      nglGetPixelMapuiv(var0, var1);
   }

   public static void nglGetPointerv(int var0, long var1) {
      GL11C.nglGetPointerv(var0, var1);
   }

   public static void glGetPointerv(@NativeType("GLenum") int var0, @NativeType("void **") PointerBuffer var1) {
      GL11C.glGetPointerv(var0, var1);
   }

   @NativeType("void")
   public static long glGetPointer(@NativeType("GLenum") int var0) {
      return GL11C.glGetPointer(var0);
   }

   public static native void nglGetPolygonStipple(long var0);

   public static void glGetPolygonStipple(@NativeType("void *") ByteBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 128);
      }

      nglGetPolygonStipple(MemoryUtil.memAddress(var0));
   }

   public static void glGetPolygonStipple(@NativeType("void *") long var0) {
      nglGetPolygonStipple(var0);
   }

   public static long nglGetString(int var0) {
      return GL11C.nglGetString(var0);
   }

   @Nullable
   @NativeType("GLubyte const *")
   public static String glGetString(@NativeType("GLenum") int var0) {
      return GL11C.glGetString(var0);
   }

   public static native void nglGetTexEnviv(int var0, int var1, long var2);

   public static void glGetTexEnviv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLint *") IntBuffer var2) {
      if (Checks.CHECKS) {
         Checks.check(var2, 1);
      }

      nglGetTexEnviv(var0, var1, MemoryUtil.memAddress(var2));
   }

   @NativeType("void")
   public static int glGetTexEnvi(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1) {
      MemoryStack var2 = MemoryStack.stackGet();
      int var3 = var2.getPointer();

      try {
         IntBuffer var4 = var2.callocInt(1);
         nglGetTexEnviv(var0, var1, MemoryUtil.memAddress(var4));
         return var4.get(0);
      } finally {
         var2.setPointer(var3);
      }
   }

   public static native void nglGetTexEnvfv(int var0, int var1, long var2);

   public static void glGetTexEnvfv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLfloat *") FloatBuffer var2) {
      if (Checks.CHECKS) {
         Checks.check(var2, 1);
      }

      nglGetTexEnvfv(var0, var1, MemoryUtil.memAddress(var2));
   }

   @NativeType("void")
   public static float glGetTexEnvf(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1) {
      MemoryStack var2 = MemoryStack.stackGet();
      int var3 = var2.getPointer();

      try {
         FloatBuffer var4 = var2.callocFloat(1);
         nglGetTexEnvfv(var0, var1, MemoryUtil.memAddress(var4));
         return var4.get(0);
      } finally {
         var2.setPointer(var3);
      }
   }

   public static native void nglGetTexGeniv(int var0, int var1, long var2);

   public static void glGetTexGeniv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLint *") IntBuffer var2) {
      if (Checks.CHECKS) {
         Checks.check(var2, 1);
      }

      nglGetTexGeniv(var0, var1, MemoryUtil.memAddress(var2));
   }

   @NativeType("void")
   public static int glGetTexGeni(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1) {
      MemoryStack var2 = MemoryStack.stackGet();
      int var3 = var2.getPointer();

      try {
         IntBuffer var4 = var2.callocInt(1);
         nglGetTexGeniv(var0, var1, MemoryUtil.memAddress(var4));
         return var4.get(0);
      } finally {
         var2.setPointer(var3);
      }
   }

   public static native void nglGetTexGenfv(int var0, int var1, long var2);

   public static void glGetTexGenfv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLfloat *") FloatBuffer var2) {
      if (Checks.CHECKS) {
         Checks.check(var2, 4);
      }

      nglGetTexGenfv(var0, var1, MemoryUtil.memAddress(var2));
   }

   @NativeType("void")
   public static float glGetTexGenf(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1) {
      MemoryStack var2 = MemoryStack.stackGet();
      int var3 = var2.getPointer();

      try {
         FloatBuffer var4 = var2.callocFloat(1);
         nglGetTexGenfv(var0, var1, MemoryUtil.memAddress(var4));
         return var4.get(0);
      } finally {
         var2.setPointer(var3);
      }
   }

   public static native void nglGetTexGendv(int var0, int var1, long var2);

   public static void glGetTexGendv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLdouble *") DoubleBuffer var2) {
      if (Checks.CHECKS) {
         Checks.check(var2, 4);
      }

      nglGetTexGendv(var0, var1, MemoryUtil.memAddress(var2));
   }

   @NativeType("void")
   public static double glGetTexGend(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1) {
      MemoryStack var2 = MemoryStack.stackGet();
      int var3 = var2.getPointer();

      try {
         DoubleBuffer var4 = var2.callocDouble(1);
         nglGetTexGendv(var0, var1, MemoryUtil.memAddress(var4));
         return var4.get(0);
      } finally {
         var2.setPointer(var3);
      }
   }

   public static void nglGetTexImage(int var0, int var1, int var2, int var3, long var4) {
      GL11C.nglGetTexImage(var0, var1, var2, var3, var4);
   }

   public static void glGetTexImage(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLenum") int var2,
      @NativeType("GLenum") int var3,
      @NativeType("void *") ByteBuffer var4
   ) {
      GL11C.glGetTexImage(var0, var1, var2, var3, var4);
   }

   public static void glGetTexImage(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLenum") int var2,
      @NativeType("GLenum") int var3,
      @NativeType("void *") long var4
   ) {
      GL11C.glGetTexImage(var0, var1, var2, var3, var4);
   }

   public static void glGetTexImage(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLenum") int var2,
      @NativeType("GLenum") int var3,
      @NativeType("void *") ShortBuffer var4
   ) {
      GL11C.glGetTexImage(var0, var1, var2, var3, var4);
   }

   public static void glGetTexImage(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLenum") int var2,
      @NativeType("GLenum") int var3,
      @NativeType("void *") IntBuffer var4
   ) {
      GL11C.glGetTexImage(var0, var1, var2, var3, var4);
   }

   public static void glGetTexImage(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLenum") int var2,
      @NativeType("GLenum") int var3,
      @NativeType("void *") FloatBuffer var4
   ) {
      GL11C.glGetTexImage(var0, var1, var2, var3, var4);
   }

   public static void glGetTexImage(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLenum") int var2,
      @NativeType("GLenum") int var3,
      @NativeType("void *") DoubleBuffer var4
   ) {
      GL11C.glGetTexImage(var0, var1, var2, var3, var4);
   }

   public static void nglGetTexLevelParameteriv(int var0, int var1, int var2, long var3) {
      GL11C.nglGetTexLevelParameteriv(var0, var1, var2, var3);
   }

   public static void glGetTexLevelParameteriv(
      @NativeType("GLenum") int var0, @NativeType("GLint") int var1, @NativeType("GLenum") int var2, @NativeType("GLint *") IntBuffer var3
   ) {
      GL11C.glGetTexLevelParameteriv(var0, var1, var2, var3);
   }

   @NativeType("void")
   public static int glGetTexLevelParameteri(@NativeType("GLenum") int var0, @NativeType("GLint") int var1, @NativeType("GLenum") int var2) {
      return GL11C.glGetTexLevelParameteri(var0, var1, var2);
   }

   public static void nglGetTexLevelParameterfv(int var0, int var1, int var2, long var3) {
      GL11C.nglGetTexLevelParameterfv(var0, var1, var2, var3);
   }

   public static void glGetTexLevelParameterfv(
      @NativeType("GLenum") int var0, @NativeType("GLint") int var1, @NativeType("GLenum") int var2, @NativeType("GLfloat *") FloatBuffer var3
   ) {
      GL11C.glGetTexLevelParameterfv(var0, var1, var2, var3);
   }

   @NativeType("void")
   public static float glGetTexLevelParameterf(@NativeType("GLenum") int var0, @NativeType("GLint") int var1, @NativeType("GLenum") int var2) {
      return GL11C.glGetTexLevelParameterf(var0, var1, var2);
   }

   public static void nglGetTexParameteriv(int var0, int var1, long var2) {
      GL11C.nglGetTexParameteriv(var0, var1, var2);
   }

   public static void glGetTexParameteriv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLint *") IntBuffer var2) {
      GL11C.glGetTexParameteriv(var0, var1, var2);
   }

   @NativeType("void")
   public static int glGetTexParameteri(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1) {
      return GL11C.glGetTexParameteri(var0, var1);
   }

   public static void nglGetTexParameterfv(int var0, int var1, long var2) {
      GL11C.nglGetTexParameterfv(var0, var1, var2);
   }

   public static void glGetTexParameterfv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLfloat *") FloatBuffer var2) {
      GL11C.glGetTexParameterfv(var0, var1, var2);
   }

   @NativeType("void")
   public static float glGetTexParameterf(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1) {
      return GL11C.glGetTexParameterf(var0, var1);
   }

   public static void glHint(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1) {
      GL11C.glHint(var0, var1);
   }

   public static native void glIndexi(@NativeType("GLint") int var0);

   public static native void glIndexub(@NativeType("GLubyte") byte var0);

   public static native void glIndexs(@NativeType("GLshort") short var0);

   public static native void glIndexf(@NativeType("GLfloat") float var0);

   public static native void glIndexd(@NativeType("GLdouble") double var0);

   public static native void nglIndexiv(long var0);

   public static void glIndexiv(@NativeType("GLint const *") IntBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 1);
      }

      nglIndexiv(MemoryUtil.memAddress(var0));
   }

   public static native void nglIndexubv(long var0);

   public static void glIndexubv(@NativeType("GLubyte const *") ByteBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 1);
      }

      nglIndexubv(MemoryUtil.memAddress(var0));
   }

   public static native void nglIndexsv(long var0);

   public static void glIndexsv(@NativeType("GLshort const *") ShortBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 1);
      }

      nglIndexsv(MemoryUtil.memAddress(var0));
   }

   public static native void nglIndexfv(long var0);

   public static void glIndexfv(@NativeType("GLfloat const *") FloatBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 1);
      }

      nglIndexfv(MemoryUtil.memAddress(var0));
   }

   public static native void nglIndexdv(long var0);

   public static void glIndexdv(@NativeType("GLdouble const *") DoubleBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 1);
      }

      nglIndexdv(MemoryUtil.memAddress(var0));
   }

   public static native void glIndexMask(@NativeType("GLuint") int var0);

   public static native void nglIndexPointer(int var0, int var1, long var2);

   public static void glIndexPointer(@NativeType("GLenum") int var0, @NativeType("GLsizei") int var1, @NativeType("void const *") ByteBuffer var2) {
      nglIndexPointer(var0, var1, MemoryUtil.memAddress(var2));
   }

   public static void glIndexPointer(@NativeType("GLenum") int var0, @NativeType("GLsizei") int var1, @NativeType("void const *") long var2) {
      nglIndexPointer(var0, var1, var2);
   }

   public static void glIndexPointer(@NativeType("GLsizei") int var0, @NativeType("void const *") ByteBuffer var1) {
      nglIndexPointer(5121, var0, MemoryUtil.memAddress(var1));
   }

   public static void glIndexPointer(@NativeType("GLsizei") int var0, @NativeType("void const *") ShortBuffer var1) {
      nglIndexPointer(5122, var0, MemoryUtil.memAddress(var1));
   }

   public static void glIndexPointer(@NativeType("GLsizei") int var0, @NativeType("void const *") IntBuffer var1) {
      nglIndexPointer(5124, var0, MemoryUtil.memAddress(var1));
   }

   public static native void glInitNames();

   public static native void nglInterleavedArrays(int var0, int var1, long var2);

   public static void glInterleavedArrays(@NativeType("GLenum") int var0, @NativeType("GLsizei") int var1, @NativeType("void const *") ByteBuffer var2) {
      nglInterleavedArrays(var0, var1, MemoryUtil.memAddress(var2));
   }

   public static void glInterleavedArrays(@NativeType("GLenum") int var0, @NativeType("GLsizei") int var1, @NativeType("void const *") long var2) {
      nglInterleavedArrays(var0, var1, var2);
   }

   public static void glInterleavedArrays(@NativeType("GLenum") int var0, @NativeType("GLsizei") int var1, @NativeType("void const *") ShortBuffer var2) {
      nglInterleavedArrays(var0, var1, MemoryUtil.memAddress(var2));
   }

   public static void glInterleavedArrays(@NativeType("GLenum") int var0, @NativeType("GLsizei") int var1, @NativeType("void const *") IntBuffer var2) {
      nglInterleavedArrays(var0, var1, MemoryUtil.memAddress(var2));
   }

   public static void glInterleavedArrays(@NativeType("GLenum") int var0, @NativeType("GLsizei") int var1, @NativeType("void const *") FloatBuffer var2) {
      nglInterleavedArrays(var0, var1, MemoryUtil.memAddress(var2));
   }

   public static void glInterleavedArrays(@NativeType("GLenum") int var0, @NativeType("GLsizei") int var1, @NativeType("void const *") DoubleBuffer var2) {
      nglInterleavedArrays(var0, var1, MemoryUtil.memAddress(var2));
   }

   @NativeType("GLboolean")
   public static boolean glIsEnabled(@NativeType("GLenum") int var0) {
      return GL11C.glIsEnabled(var0);
   }

   @NativeType("GLboolean")
   public static native boolean glIsList(@NativeType("GLuint") int var0);

   @NativeType("GLboolean")
   public static boolean glIsTexture(@NativeType("GLuint") int var0) {
      return GL11C.glIsTexture(var0);
   }

   public static native void glLightModeli(@NativeType("GLenum") int var0, @NativeType("GLint") int var1);

   public static native void glLightModelf(@NativeType("GLenum") int var0, @NativeType("GLfloat") float var1);

   public static native void nglLightModeliv(int var0, long var1);

   public static void glLightModeliv(@NativeType("GLenum") int var0, @NativeType("GLint const *") IntBuffer var1) {
      if (Checks.CHECKS) {
         Checks.check(var1, 4);
      }

      nglLightModeliv(var0, MemoryUtil.memAddress(var1));
   }

   public static native void nglLightModelfv(int var0, long var1);

   public static void glLightModelfv(@NativeType("GLenum") int var0, @NativeType("GLfloat const *") FloatBuffer var1) {
      if (Checks.CHECKS) {
         Checks.check(var1, 4);
      }

      nglLightModelfv(var0, MemoryUtil.memAddress(var1));
   }

   public static native void glLighti(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLint") int var2);

   public static native void glLightf(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLfloat") float var2);

   public static native void nglLightiv(int var0, int var1, long var2);

   public static void glLightiv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLint const *") IntBuffer var2) {
      if (Checks.CHECKS) {
         Checks.check(var2, 4);
      }

      nglLightiv(var0, var1, MemoryUtil.memAddress(var2));
   }

   public static native void nglLightfv(int var0, int var1, long var2);

   public static void glLightfv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLfloat const *") FloatBuffer var2) {
      if (Checks.CHECKS) {
         Checks.check(var2, 4);
      }

      nglLightfv(var0, var1, MemoryUtil.memAddress(var2));
   }

   public static native void glLineStipple(@NativeType("GLint") int var0, @NativeType("GLushort") short var1);

   public static void glLineWidth(@NativeType("GLfloat") float var0) {
      GL11C.glLineWidth(var0);
   }

   public static native void glListBase(@NativeType("GLuint") int var0);

   public static native void nglLoadMatrixf(long var0);

   public static void glLoadMatrixf(@NativeType("GLfloat const *") FloatBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 16);
      }

      nglLoadMatrixf(MemoryUtil.memAddress(var0));
   }

   public static native void nglLoadMatrixd(long var0);

   public static void glLoadMatrixd(@NativeType("GLdouble const *") DoubleBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 16);
      }

      nglLoadMatrixd(MemoryUtil.memAddress(var0));
   }

   public static native void glLoadIdentity();

   public static native void glLoadName(@NativeType("GLuint") int var0);

   public static void glLogicOp(@NativeType("GLenum") int var0) {
      GL11C.glLogicOp(var0);
   }

   public static native void nglMap1f(int var0, float var1, float var2, int var3, int var4, long var5);

   public static void glMap1f(
      @NativeType("GLenum") int var0,
      @NativeType("GLfloat") float var1,
      @NativeType("GLfloat") float var2,
      @NativeType("GLint") int var3,
      @NativeType("GLint") int var4,
      @NativeType("GLfloat const *") FloatBuffer var5
   ) {
      if (Checks.CHECKS) {
         Checks.check(var5, var4 * var3);
      }

      nglMap1f(var0, var1, var2, var3, var4, MemoryUtil.memAddress(var5));
   }

   public static native void nglMap1d(int var0, double var1, double var3, int var5, int var6, long var7);

   public static void glMap1d(
      @NativeType("GLenum") int var0,
      @NativeType("GLdouble") double var1,
      @NativeType("GLdouble") double var3,
      @NativeType("GLint") int var5,
      @NativeType("GLint") int var6,
      @NativeType("GLdouble const *") DoubleBuffer var7
   ) {
      if (Checks.CHECKS) {
         Checks.check(var7, var5 * var6);
      }

      nglMap1d(var0, var1, var3, var5, var6, MemoryUtil.memAddress(var7));
   }

   public static native void nglMap2f(int var0, float var1, float var2, int var3, int var4, float var5, float var6, int var7, int var8, long var9);

   public static void glMap2f(
      @NativeType("GLenum") int var0,
      @NativeType("GLfloat") float var1,
      @NativeType("GLfloat") float var2,
      @NativeType("GLint") int var3,
      @NativeType("GLint") int var4,
      @NativeType("GLfloat") float var5,
      @NativeType("GLfloat") float var6,
      @NativeType("GLint") int var7,
      @NativeType("GLint") int var8,
      @NativeType("GLfloat const *") FloatBuffer var9
   ) {
      if (Checks.CHECKS) {
         Checks.check(var9, var3 * var4 * var7 * var8);
      }

      nglMap2f(var0, var1, var2, var3, var4, var5, var6, var7, var8, MemoryUtil.memAddress(var9));
   }

   public static native void nglMap2d(int var0, double var1, double var3, int var5, int var6, double var7, double var9, int var11, int var12, long var13);

   public static void glMap2d(
      @NativeType("GLenum") int var0,
      @NativeType("GLdouble") double var1,
      @NativeType("GLdouble") double var3,
      @NativeType("GLint") int var5,
      @NativeType("GLint") int var6,
      @NativeType("GLdouble") double var7,
      @NativeType("GLdouble") double var9,
      @NativeType("GLint") int var11,
      @NativeType("GLint") int var12,
      @NativeType("GLdouble const *") DoubleBuffer var13
   ) {
      if (Checks.CHECKS) {
         Checks.check(var13, var5 * var6 * var11 * var12);
      }

      nglMap2d(var0, var1, var3, var5, var6, var7, var9, var11, var12, MemoryUtil.memAddress(var13));
   }

   public static native void glMapGrid1f(@NativeType("GLint") int var0, @NativeType("GLfloat") float var1, @NativeType("GLfloat") float var2);

   public static native void glMapGrid1d(@NativeType("GLint") int var0, @NativeType("GLdouble") double var1, @NativeType("GLdouble") double var3);

   public static native void glMapGrid2f(
      @NativeType("GLint") int var0,
      @NativeType("GLfloat") float var1,
      @NativeType("GLfloat") float var2,
      @NativeType("GLint") int var3,
      @NativeType("GLfloat") float var4,
      @NativeType("GLfloat") float var5
   );

   public static native void glMapGrid2d(
      @NativeType("GLint") int var0,
      @NativeType("GLdouble") double var1,
      @NativeType("GLdouble") double var3,
      @NativeType("GLint") int var5,
      @NativeType("GLdouble") double var6,
      @NativeType("GLdouble") double var8
   );

   public static native void glMateriali(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLint") int var2);

   public static native void glMaterialf(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLfloat") float var2);

   public static native void nglMaterialiv(int var0, int var1, long var2);

   public static void glMaterialiv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLint const *") IntBuffer var2) {
      if (Checks.CHECKS) {
         Checks.check(var2, 4);
      }

      nglMaterialiv(var0, var1, MemoryUtil.memAddress(var2));
   }

   public static native void nglMaterialfv(int var0, int var1, long var2);

   public static void glMaterialfv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLfloat const *") FloatBuffer var2) {
      if (Checks.CHECKS) {
         Checks.check(var2, 4);
      }

      nglMaterialfv(var0, var1, MemoryUtil.memAddress(var2));
   }

   public static native void glMatrixMode(@NativeType("GLenum") int var0);

   public static native void nglMultMatrixf(long var0);

   public static void glMultMatrixf(@NativeType("GLfloat const *") FloatBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 16);
      }

      nglMultMatrixf(MemoryUtil.memAddress(var0));
   }

   public static native void nglMultMatrixd(long var0);

   public static void glMultMatrixd(@NativeType("GLdouble const *") DoubleBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 16);
      }

      nglMultMatrixd(MemoryUtil.memAddress(var0));
   }

   public static native void glFrustum(
      @NativeType("GLdouble") double var0,
      @NativeType("GLdouble") double var2,
      @NativeType("GLdouble") double var4,
      @NativeType("GLdouble") double var6,
      @NativeType("GLdouble") double var8,
      @NativeType("GLdouble") double var10
   );

   public static native void glNewList(@NativeType("GLuint") int var0, @NativeType("GLenum") int var1);

   public static native void glEndList();

   public static native void glNormal3f(@NativeType("GLfloat") float var0, @NativeType("GLfloat") float var1, @NativeType("GLfloat") float var2);

   public static native void glNormal3b(@NativeType("GLbyte") byte var0, @NativeType("GLbyte") byte var1, @NativeType("GLbyte") byte var2);

   public static native void glNormal3s(@NativeType("GLshort") short var0, @NativeType("GLshort") short var1, @NativeType("GLshort") short var2);

   public static native void glNormal3i(@NativeType("GLint") int var0, @NativeType("GLint") int var1, @NativeType("GLint") int var2);

   public static native void glNormal3d(@NativeType("GLdouble") double var0, @NativeType("GLdouble") double var2, @NativeType("GLdouble") double var4);

   public static native void nglNormal3fv(long var0);

   public static void glNormal3fv(@NativeType("GLfloat const *") FloatBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 3);
      }

      nglNormal3fv(MemoryUtil.memAddress(var0));
   }

   public static native void nglNormal3bv(long var0);

   public static void glNormal3bv(@NativeType("GLbyte const *") ByteBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 3);
      }

      nglNormal3bv(MemoryUtil.memAddress(var0));
   }

   public static native void nglNormal3sv(long var0);

   public static void glNormal3sv(@NativeType("GLshort const *") ShortBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 3);
      }

      nglNormal3sv(MemoryUtil.memAddress(var0));
   }

   public static native void nglNormal3iv(long var0);

   public static void glNormal3iv(@NativeType("GLint const *") IntBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 3);
      }

      nglNormal3iv(MemoryUtil.memAddress(var0));
   }

   public static native void nglNormal3dv(long var0);

   public static void glNormal3dv(@NativeType("GLdouble const *") DoubleBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 3);
      }

      nglNormal3dv(MemoryUtil.memAddress(var0));
   }

   public static native void nglNormalPointer(int var0, int var1, long var2);

   public static void glNormalPointer(@NativeType("GLenum") int var0, @NativeType("GLsizei") int var1, @NativeType("void const *") ByteBuffer var2) {
      nglNormalPointer(var0, var1, MemoryUtil.memAddress(var2));
   }

   public static void glNormalPointer(@NativeType("GLenum") int var0, @NativeType("GLsizei") int var1, @NativeType("void const *") long var2) {
      nglNormalPointer(var0, var1, var2);
   }

   public static void glNormalPointer(@NativeType("GLenum") int var0, @NativeType("GLsizei") int var1, @NativeType("void const *") ShortBuffer var2) {
      nglNormalPointer(var0, var1, MemoryUtil.memAddress(var2));
   }

   public static void glNormalPointer(@NativeType("GLenum") int var0, @NativeType("GLsizei") int var1, @NativeType("void const *") IntBuffer var2) {
      nglNormalPointer(var0, var1, MemoryUtil.memAddress(var2));
   }

   public static void glNormalPointer(@NativeType("GLenum") int var0, @NativeType("GLsizei") int var1, @NativeType("void const *") FloatBuffer var2) {
      nglNormalPointer(var0, var1, MemoryUtil.memAddress(var2));
   }

   public static native void glOrtho(
      @NativeType("GLdouble") double var0,
      @NativeType("GLdouble") double var2,
      @NativeType("GLdouble") double var4,
      @NativeType("GLdouble") double var6,
      @NativeType("GLdouble") double var8,
      @NativeType("GLdouble") double var10
   );

   public static native void glPassThrough(@NativeType("GLfloat") float var0);

   public static native void nglPixelMapfv(int var0, int var1, long var2);

   public static void glPixelMapfv(@NativeType("GLenum") int var0, @NativeType("GLsizei") int var1, @NativeType("GLfloat const *") long var2) {
      nglPixelMapfv(var0, var1, var2);
   }

   public static void glPixelMapfv(@NativeType("GLenum") int var0, @NativeType("GLfloat const *") FloatBuffer var1) {
      nglPixelMapfv(var0, var1.remaining(), MemoryUtil.memAddress(var1));
   }

   public static native void nglPixelMapusv(int var0, int var1, long var2);

   public static void glPixelMapusv(@NativeType("GLenum") int var0, @NativeType("GLsizei") int var1, @NativeType("GLushort const *") long var2) {
      nglPixelMapusv(var0, var1, var2);
   }

   public static void glPixelMapusv(@NativeType("GLenum") int var0, @NativeType("GLushort const *") ShortBuffer var1) {
      nglPixelMapusv(var0, var1.remaining(), MemoryUtil.memAddress(var1));
   }

   public static native void nglPixelMapuiv(int var0, int var1, long var2);

   public static void glPixelMapuiv(@NativeType("GLenum") int var0, @NativeType("GLsizei") int var1, @NativeType("GLuint const *") long var2) {
      nglPixelMapuiv(var0, var1, var2);
   }

   public static void glPixelMapuiv(@NativeType("GLenum") int var0, @NativeType("GLuint const *") IntBuffer var1) {
      nglPixelMapuiv(var0, var1.remaining(), MemoryUtil.memAddress(var1));
   }

   public static void glPixelStorei(@NativeType("GLenum") int var0, @NativeType("GLint") int var1) {
      GL11C.glPixelStorei(var0, var1);
   }

   public static void glPixelStoref(@NativeType("GLenum") int var0, @NativeType("GLfloat") float var1) {
      GL11C.glPixelStoref(var0, var1);
   }

   public static native void glPixelTransferi(@NativeType("GLenum") int var0, @NativeType("GLint") int var1);

   public static native void glPixelTransferf(@NativeType("GLenum") int var0, @NativeType("GLfloat") float var1);

   public static native void glPixelZoom(@NativeType("GLfloat") float var0, @NativeType("GLfloat") float var1);

   public static void glPointSize(@NativeType("GLfloat") float var0) {
      GL11C.glPointSize(var0);
   }

   public static void glPolygonMode(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1) {
      GL11C.glPolygonMode(var0, var1);
   }

   public static void glPolygonOffset(@NativeType("GLfloat") float var0, @NativeType("GLfloat") float var1) {
      GL11C.glPolygonOffset(var0, var1);
   }

   public static native void nglPolygonStipple(long var0);

   public static void glPolygonStipple(@NativeType("GLubyte const *") ByteBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 128);
      }

      nglPolygonStipple(MemoryUtil.memAddress(var0));
   }

   public static void glPolygonStipple(@NativeType("GLubyte const *") long var0) {
      nglPolygonStipple(var0);
   }

   public static native void glPushAttrib(@NativeType("GLbitfield") int var0);

   public static native void glPushClientAttrib(@NativeType("GLbitfield") int var0);

   public static native void glPopAttrib();

   public static native void glPopClientAttrib();

   public static native void glPopMatrix();

   public static native void glPopName();

   public static native void nglPrioritizeTextures(int var0, long var1, long var3);

   public static void glPrioritizeTextures(@NativeType("GLuint const *") IntBuffer var0, @NativeType("GLfloat const *") FloatBuffer var1) {
      if (Checks.CHECKS) {
         Checks.check(var1, var0.remaining());
      }

      nglPrioritizeTextures(var0.remaining(), MemoryUtil.memAddress(var0), MemoryUtil.memAddress(var1));
   }

   public static native void glPushMatrix();

   public static native void glPushName(@NativeType("GLuint") int var0);

   public static native void glRasterPos2i(@NativeType("GLint") int var0, @NativeType("GLint") int var1);

   public static native void glRasterPos2s(@NativeType("GLshort") short var0, @NativeType("GLshort") short var1);

   public static native void glRasterPos2f(@NativeType("GLfloat") float var0, @NativeType("GLfloat") float var1);

   public static native void glRasterPos2d(@NativeType("GLdouble") double var0, @NativeType("GLdouble") double var2);

   public static native void nglRasterPos2iv(long var0);

   public static void glRasterPos2iv(@NativeType("GLint const *") IntBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 2);
      }

      nglRasterPos2iv(MemoryUtil.memAddress(var0));
   }

   public static native void nglRasterPos2sv(long var0);

   public static void glRasterPos2sv(@NativeType("GLshort const *") ShortBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 2);
      }

      nglRasterPos2sv(MemoryUtil.memAddress(var0));
   }

   public static native void nglRasterPos2fv(long var0);

   public static void glRasterPos2fv(@NativeType("GLfloat const *") FloatBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 2);
      }

      nglRasterPos2fv(MemoryUtil.memAddress(var0));
   }

   public static native void nglRasterPos2dv(long var0);

   public static void glRasterPos2dv(@NativeType("GLdouble const *") DoubleBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 2);
      }

      nglRasterPos2dv(MemoryUtil.memAddress(var0));
   }

   public static native void glRasterPos3i(@NativeType("GLint") int var0, @NativeType("GLint") int var1, @NativeType("GLint") int var2);

   public static native void glRasterPos3s(@NativeType("GLshort") short var0, @NativeType("GLshort") short var1, @NativeType("GLshort") short var2);

   public static native void glRasterPos3f(@NativeType("GLfloat") float var0, @NativeType("GLfloat") float var1, @NativeType("GLfloat") float var2);

   public static native void glRasterPos3d(@NativeType("GLdouble") double var0, @NativeType("GLdouble") double var2, @NativeType("GLdouble") double var4);

   public static native void nglRasterPos3iv(long var0);

   public static void glRasterPos3iv(@NativeType("GLint const *") IntBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 3);
      }

      nglRasterPos3iv(MemoryUtil.memAddress(var0));
   }

   public static native void nglRasterPos3sv(long var0);

   public static void glRasterPos3sv(@NativeType("GLshort const *") ShortBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 3);
      }

      nglRasterPos3sv(MemoryUtil.memAddress(var0));
   }

   public static native void nglRasterPos3fv(long var0);

   public static void glRasterPos3fv(@NativeType("GLfloat const *") FloatBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 3);
      }

      nglRasterPos3fv(MemoryUtil.memAddress(var0));
   }

   public static native void nglRasterPos3dv(long var0);

   public static void glRasterPos3dv(@NativeType("GLdouble const *") DoubleBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 3);
      }

      nglRasterPos3dv(MemoryUtil.memAddress(var0));
   }

   public static native void glRasterPos4i(
      @NativeType("GLint") int var0, @NativeType("GLint") int var1, @NativeType("GLint") int var2, @NativeType("GLint") int var3
   );

   public static native void glRasterPos4s(
      @NativeType("GLshort") short var0, @NativeType("GLshort") short var1, @NativeType("GLshort") short var2, @NativeType("GLshort") short var3
   );

   public static native void glRasterPos4f(
      @NativeType("GLfloat") float var0, @NativeType("GLfloat") float var1, @NativeType("GLfloat") float var2, @NativeType("GLfloat") float var3
   );

   public static native void glRasterPos4d(
      @NativeType("GLdouble") double var0, @NativeType("GLdouble") double var2, @NativeType("GLdouble") double var4, @NativeType("GLdouble") double var6
   );

   public static native void nglRasterPos4iv(long var0);

   public static void glRasterPos4iv(@NativeType("GLint const *") IntBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 4);
      }

      nglRasterPos4iv(MemoryUtil.memAddress(var0));
   }

   public static native void nglRasterPos4sv(long var0);

   public static void glRasterPos4sv(@NativeType("GLshort const *") ShortBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 4);
      }

      nglRasterPos4sv(MemoryUtil.memAddress(var0));
   }

   public static native void nglRasterPos4fv(long var0);

   public static void glRasterPos4fv(@NativeType("GLfloat const *") FloatBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 4);
      }

      nglRasterPos4fv(MemoryUtil.memAddress(var0));
   }

   public static native void nglRasterPos4dv(long var0);

   public static void glRasterPos4dv(@NativeType("GLdouble const *") DoubleBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 4);
      }

      nglRasterPos4dv(MemoryUtil.memAddress(var0));
   }

   public static void glReadBuffer(@NativeType("GLenum") int var0) {
      GL11C.glReadBuffer(var0);
   }

   public static void nglReadPixels(int var0, int var1, int var2, int var3, int var4, int var5, long var6) {
      GL11C.nglReadPixels(var0, var1, var2, var3, var4, var5, var6);
   }

   public static void glReadPixels(
      @NativeType("GLint") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLsizei") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLenum") int var4,
      @NativeType("GLenum") int var5,
      @NativeType("void *") ByteBuffer var6
   ) {
      GL11C.glReadPixels(var0, var1, var2, var3, var4, var5, var6);
   }

   public static void glReadPixels(
      @NativeType("GLint") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLsizei") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLenum") int var4,
      @NativeType("GLenum") int var5,
      @NativeType("void *") long var6
   ) {
      GL11C.glReadPixels(var0, var1, var2, var3, var4, var5, var6);
   }

   public static void glReadPixels(
      @NativeType("GLint") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLsizei") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLenum") int var4,
      @NativeType("GLenum") int var5,
      @NativeType("void *") ShortBuffer var6
   ) {
      GL11C.glReadPixels(var0, var1, var2, var3, var4, var5, var6);
   }

   public static void glReadPixels(
      @NativeType("GLint") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLsizei") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLenum") int var4,
      @NativeType("GLenum") int var5,
      @NativeType("void *") IntBuffer var6
   ) {
      GL11C.glReadPixels(var0, var1, var2, var3, var4, var5, var6);
   }

   public static void glReadPixels(
      @NativeType("GLint") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLsizei") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLenum") int var4,
      @NativeType("GLenum") int var5,
      @NativeType("void *") FloatBuffer var6
   ) {
      GL11C.glReadPixels(var0, var1, var2, var3, var4, var5, var6);
   }

   public static native void glRecti(@NativeType("GLint") int var0, @NativeType("GLint") int var1, @NativeType("GLint") int var2, @NativeType("GLint") int var3);

   public static native void glRects(
      @NativeType("GLshort") short var0, @NativeType("GLshort") short var1, @NativeType("GLshort") short var2, @NativeType("GLshort") short var3
   );

   public static native void glRectf(
      @NativeType("GLfloat") float var0, @NativeType("GLfloat") float var1, @NativeType("GLfloat") float var2, @NativeType("GLfloat") float var3
   );

   public static native void glRectd(
      @NativeType("GLdouble") double var0, @NativeType("GLdouble") double var2, @NativeType("GLdouble") double var4, @NativeType("GLdouble") double var6
   );

   public static native void nglRectiv(long var0, long var2);

   public static void glRectiv(@NativeType("GLint const *") IntBuffer var0, @NativeType("GLint const *") IntBuffer var1) {
      if (Checks.CHECKS) {
         Checks.check(var0, 2);
         Checks.check(var1, 2);
      }

      nglRectiv(MemoryUtil.memAddress(var0), MemoryUtil.memAddress(var1));
   }

   public static native void nglRectsv(long var0, long var2);

   public static void glRectsv(@NativeType("GLshort const *") ShortBuffer var0, @NativeType("GLshort const *") ShortBuffer var1) {
      if (Checks.CHECKS) {
         Checks.check(var0, 2);
         Checks.check(var1, 2);
      }

      nglRectsv(MemoryUtil.memAddress(var0), MemoryUtil.memAddress(var1));
   }

   public static native void nglRectfv(long var0, long var2);

   public static void glRectfv(@NativeType("GLfloat const *") FloatBuffer var0, @NativeType("GLfloat const *") FloatBuffer var1) {
      if (Checks.CHECKS) {
         Checks.check(var0, 2);
         Checks.check(var1, 2);
      }

      nglRectfv(MemoryUtil.memAddress(var0), MemoryUtil.memAddress(var1));
   }

   public static native void nglRectdv(long var0, long var2);

   public static void glRectdv(@NativeType("GLdouble const *") DoubleBuffer var0, @NativeType("GLdouble const *") DoubleBuffer var1) {
      if (Checks.CHECKS) {
         Checks.check(var0, 2);
         Checks.check(var1, 2);
      }

      nglRectdv(MemoryUtil.memAddress(var0), MemoryUtil.memAddress(var1));
   }

   @NativeType("GLint")
   public static native int glRenderMode(@NativeType("GLenum") int var0);

   public static native void glRotatef(
      @NativeType("GLfloat") float var0, @NativeType("GLfloat") float var1, @NativeType("GLfloat") float var2, @NativeType("GLfloat") float var3
   );

   public static native void glRotated(
      @NativeType("GLdouble") double var0, @NativeType("GLdouble") double var2, @NativeType("GLdouble") double var4, @NativeType("GLdouble") double var6
   );

   public static native void glScalef(@NativeType("GLfloat") float var0, @NativeType("GLfloat") float var1, @NativeType("GLfloat") float var2);

   public static native void glScaled(@NativeType("GLdouble") double var0, @NativeType("GLdouble") double var2, @NativeType("GLdouble") double var4);

   public static void glScissor(@NativeType("GLint") int var0, @NativeType("GLint") int var1, @NativeType("GLsizei") int var2, @NativeType("GLsizei") int var3) {
      GL11C.glScissor(var0, var1, var2, var3);
   }

   public static native void nglSelectBuffer(int var0, long var1);

   public static void glSelectBuffer(@NativeType("GLuint *") IntBuffer var0) {
      nglSelectBuffer(var0.remaining(), MemoryUtil.memAddress(var0));
   }

   public static native void glShadeModel(@NativeType("GLenum") int var0);

   public static void glStencilFunc(@NativeType("GLenum") int var0, @NativeType("GLint") int var1, @NativeType("GLuint") int var2) {
      GL11C.glStencilFunc(var0, var1, var2);
   }

   public static void glStencilMask(@NativeType("GLuint") int var0) {
      GL11C.glStencilMask(var0);
   }

   public static void glStencilOp(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLenum") int var2) {
      GL11C.glStencilOp(var0, var1, var2);
   }

   public static native void glTexCoord1f(@NativeType("GLfloat") float var0);

   public static native void glTexCoord1s(@NativeType("GLshort") short var0);

   public static native void glTexCoord1i(@NativeType("GLint") int var0);

   public static native void glTexCoord1d(@NativeType("GLdouble") double var0);

   public static native void nglTexCoord1fv(long var0);

   public static void glTexCoord1fv(@NativeType("GLfloat const *") FloatBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 1);
      }

      nglTexCoord1fv(MemoryUtil.memAddress(var0));
   }

   public static native void nglTexCoord1sv(long var0);

   public static void glTexCoord1sv(@NativeType("GLshort const *") ShortBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 1);
      }

      nglTexCoord1sv(MemoryUtil.memAddress(var0));
   }

   public static native void nglTexCoord1iv(long var0);

   public static void glTexCoord1iv(@NativeType("GLint const *") IntBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 1);
      }

      nglTexCoord1iv(MemoryUtil.memAddress(var0));
   }

   public static native void nglTexCoord1dv(long var0);

   public static void glTexCoord1dv(@NativeType("GLdouble const *") DoubleBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 1);
      }

      nglTexCoord1dv(MemoryUtil.memAddress(var0));
   }

   public static native void glTexCoord2f(@NativeType("GLfloat") float var0, @NativeType("GLfloat") float var1);

   public static native void glTexCoord2s(@NativeType("GLshort") short var0, @NativeType("GLshort") short var1);

   public static native void glTexCoord2i(@NativeType("GLint") int var0, @NativeType("GLint") int var1);

   public static native void glTexCoord2d(@NativeType("GLdouble") double var0, @NativeType("GLdouble") double var2);

   public static native void nglTexCoord2fv(long var0);

   public static void glTexCoord2fv(@NativeType("GLfloat const *") FloatBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 2);
      }

      nglTexCoord2fv(MemoryUtil.memAddress(var0));
   }

   public static native void nglTexCoord2sv(long var0);

   public static void glTexCoord2sv(@NativeType("GLshort const *") ShortBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 2);
      }

      nglTexCoord2sv(MemoryUtil.memAddress(var0));
   }

   public static native void nglTexCoord2iv(long var0);

   public static void glTexCoord2iv(@NativeType("GLint const *") IntBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 2);
      }

      nglTexCoord2iv(MemoryUtil.memAddress(var0));
   }

   public static native void nglTexCoord2dv(long var0);

   public static void glTexCoord2dv(@NativeType("GLdouble const *") DoubleBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 2);
      }

      nglTexCoord2dv(MemoryUtil.memAddress(var0));
   }

   public static native void glTexCoord3f(@NativeType("GLfloat") float var0, @NativeType("GLfloat") float var1, @NativeType("GLfloat") float var2);

   public static native void glTexCoord3s(@NativeType("GLshort") short var0, @NativeType("GLshort") short var1, @NativeType("GLshort") short var2);

   public static native void glTexCoord3i(@NativeType("GLint") int var0, @NativeType("GLint") int var1, @NativeType("GLint") int var2);

   public static native void glTexCoord3d(@NativeType("GLdouble") double var0, @NativeType("GLdouble") double var2, @NativeType("GLdouble") double var4);

   public static native void nglTexCoord3fv(long var0);

   public static void glTexCoord3fv(@NativeType("GLfloat const *") FloatBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 3);
      }

      nglTexCoord3fv(MemoryUtil.memAddress(var0));
   }

   public static native void nglTexCoord3sv(long var0);

   public static void glTexCoord3sv(@NativeType("GLshort const *") ShortBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 3);
      }

      nglTexCoord3sv(MemoryUtil.memAddress(var0));
   }

   public static native void nglTexCoord3iv(long var0);

   public static void glTexCoord3iv(@NativeType("GLint const *") IntBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 3);
      }

      nglTexCoord3iv(MemoryUtil.memAddress(var0));
   }

   public static native void nglTexCoord3dv(long var0);

   public static void glTexCoord3dv(@NativeType("GLdouble const *") DoubleBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 3);
      }

      nglTexCoord3dv(MemoryUtil.memAddress(var0));
   }

   public static native void glTexCoord4f(
      @NativeType("GLfloat") float var0, @NativeType("GLfloat") float var1, @NativeType("GLfloat") float var2, @NativeType("GLfloat") float var3
   );

   public static native void glTexCoord4s(
      @NativeType("GLshort") short var0, @NativeType("GLshort") short var1, @NativeType("GLshort") short var2, @NativeType("GLshort") short var3
   );

   public static native void glTexCoord4i(
      @NativeType("GLint") int var0, @NativeType("GLint") int var1, @NativeType("GLint") int var2, @NativeType("GLint") int var3
   );

   public static native void glTexCoord4d(
      @NativeType("GLdouble") double var0, @NativeType("GLdouble") double var2, @NativeType("GLdouble") double var4, @NativeType("GLdouble") double var6
   );

   public static native void nglTexCoord4fv(long var0);

   public static void glTexCoord4fv(@NativeType("GLfloat const *") FloatBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 4);
      }

      nglTexCoord4fv(MemoryUtil.memAddress(var0));
   }

   public static native void nglTexCoord4sv(long var0);

   public static void glTexCoord4sv(@NativeType("GLshort const *") ShortBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 4);
      }

      nglTexCoord4sv(MemoryUtil.memAddress(var0));
   }

   public static native void nglTexCoord4iv(long var0);

   public static void glTexCoord4iv(@NativeType("GLint const *") IntBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 4);
      }

      nglTexCoord4iv(MemoryUtil.memAddress(var0));
   }

   public static native void nglTexCoord4dv(long var0);

   public static void glTexCoord4dv(@NativeType("GLdouble const *") DoubleBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 4);
      }

      nglTexCoord4dv(MemoryUtil.memAddress(var0));
   }

   public static native void nglTexCoordPointer(int var0, int var1, int var2, long var3);

   public static void glTexCoordPointer(
      @NativeType("GLint") int var0, @NativeType("GLenum") int var1, @NativeType("GLsizei") int var2, @NativeType("void const *") ByteBuffer var3
   ) {
      nglTexCoordPointer(var0, var1, var2, MemoryUtil.memAddress(var3));
   }

   public static void glTexCoordPointer(
      @NativeType("GLint") int var0, @NativeType("GLenum") int var1, @NativeType("GLsizei") int var2, @NativeType("void const *") long var3
   ) {
      nglTexCoordPointer(var0, var1, var2, var3);
   }

   public static void glTexCoordPointer(
      @NativeType("GLint") int var0, @NativeType("GLenum") int var1, @NativeType("GLsizei") int var2, @NativeType("void const *") ShortBuffer var3
   ) {
      nglTexCoordPointer(var0, var1, var2, MemoryUtil.memAddress(var3));
   }

   public static void glTexCoordPointer(
      @NativeType("GLint") int var0, @NativeType("GLenum") int var1, @NativeType("GLsizei") int var2, @NativeType("void const *") IntBuffer var3
   ) {
      nglTexCoordPointer(var0, var1, var2, MemoryUtil.memAddress(var3));
   }

   public static void glTexCoordPointer(
      @NativeType("GLint") int var0, @NativeType("GLenum") int var1, @NativeType("GLsizei") int var2, @NativeType("void const *") FloatBuffer var3
   ) {
      nglTexCoordPointer(var0, var1, var2, MemoryUtil.memAddress(var3));
   }

   public static native void glTexEnvi(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLint") int var2);

   public static native void nglTexEnviv(int var0, int var1, long var2);

   public static void glTexEnviv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLint const *") IntBuffer var2) {
      if (Checks.CHECKS) {
         Checks.check(var2, 4);
      }

      nglTexEnviv(var0, var1, MemoryUtil.memAddress(var2));
   }

   public static native void glTexEnvf(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLfloat") float var2);

   public static native void nglTexEnvfv(int var0, int var1, long var2);

   public static void glTexEnvfv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLfloat const *") FloatBuffer var2) {
      if (Checks.CHECKS) {
         Checks.check(var2, 4);
      }

      nglTexEnvfv(var0, var1, MemoryUtil.memAddress(var2));
   }

   public static native void glTexGeni(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLint") int var2);

   public static native void nglTexGeniv(int var0, int var1, long var2);

   public static void glTexGeniv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLint const *") IntBuffer var2) {
      if (Checks.CHECKS) {
         Checks.check(var2, 4);
      }

      nglTexGeniv(var0, var1, MemoryUtil.memAddress(var2));
   }

   public static native void glTexGenf(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLfloat") float var2);

   public static native void nglTexGenfv(int var0, int var1, long var2);

   public static void glTexGenfv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLfloat const *") FloatBuffer var2) {
      if (Checks.CHECKS) {
         Checks.check(var2, 4);
      }

      nglTexGenfv(var0, var1, MemoryUtil.memAddress(var2));
   }

   public static native void glTexGend(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLdouble") double var2);

   public static native void nglTexGendv(int var0, int var1, long var2);

   public static void glTexGendv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLdouble const *") DoubleBuffer var2) {
      if (Checks.CHECKS) {
         Checks.check(var2, 4);
      }

      nglTexGendv(var0, var1, MemoryUtil.memAddress(var2));
   }

   public static void nglTexImage1D(int var0, int var1, int var2, int var3, int var4, int var5, int var6, long var7) {
      GL11C.nglTexImage1D(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static void glTexImage1D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLint") int var4,
      @NativeType("GLenum") int var5,
      @NativeType("GLenum") int var6,
      @Nullable @NativeType("void const *") ByteBuffer var7
   ) {
      GL11C.glTexImage1D(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static void glTexImage1D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLint") int var4,
      @NativeType("GLenum") int var5,
      @NativeType("GLenum") int var6,
      @Nullable @NativeType("void const *") long var7
   ) {
      GL11C.glTexImage1D(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static void glTexImage1D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLint") int var4,
      @NativeType("GLenum") int var5,
      @NativeType("GLenum") int var6,
      @Nullable @NativeType("void const *") ShortBuffer var7
   ) {
      GL11C.glTexImage1D(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static void glTexImage1D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLint") int var4,
      @NativeType("GLenum") int var5,
      @NativeType("GLenum") int var6,
      @Nullable @NativeType("void const *") IntBuffer var7
   ) {
      GL11C.glTexImage1D(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static void glTexImage1D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLint") int var4,
      @NativeType("GLenum") int var5,
      @NativeType("GLenum") int var6,
      @Nullable @NativeType("void const *") FloatBuffer var7
   ) {
      GL11C.glTexImage1D(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static void glTexImage1D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLint") int var4,
      @NativeType("GLenum") int var5,
      @NativeType("GLenum") int var6,
      @Nullable @NativeType("void const *") DoubleBuffer var7
   ) {
      GL11C.glTexImage1D(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static void nglTexImage2D(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, long var8) {
      GL11C.nglTexImage2D(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static void glTexImage2D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLsizei") int var4,
      @NativeType("GLint") int var5,
      @NativeType("GLenum") int var6,
      @NativeType("GLenum") int var7,
      @Nullable @NativeType("void const *") ByteBuffer var8
   ) {
      GL11C.glTexImage2D(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static void glTexImage2D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLsizei") int var4,
      @NativeType("GLint") int var5,
      @NativeType("GLenum") int var6,
      @NativeType("GLenum") int var7,
      @Nullable @NativeType("void const *") long var8
   ) {
      GL11C.glTexImage2D(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static void glTexImage2D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLsizei") int var4,
      @NativeType("GLint") int var5,
      @NativeType("GLenum") int var6,
      @NativeType("GLenum") int var7,
      @Nullable @NativeType("void const *") ShortBuffer var8
   ) {
      GL11C.glTexImage2D(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static void glTexImage2D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLsizei") int var4,
      @NativeType("GLint") int var5,
      @NativeType("GLenum") int var6,
      @NativeType("GLenum") int var7,
      @Nullable @NativeType("void const *") IntBuffer var8
   ) {
      GL11C.glTexImage2D(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static void glTexImage2D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLsizei") int var4,
      @NativeType("GLint") int var5,
      @NativeType("GLenum") int var6,
      @NativeType("GLenum") int var7,
      @Nullable @NativeType("void const *") FloatBuffer var8
   ) {
      GL11C.glTexImage2D(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static void glTexImage2D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLsizei") int var4,
      @NativeType("GLint") int var5,
      @NativeType("GLenum") int var6,
      @NativeType("GLenum") int var7,
      @Nullable @NativeType("void const *") DoubleBuffer var8
   ) {
      GL11C.glTexImage2D(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static void glCopyTexImage1D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLenum") int var2,
      @NativeType("GLint") int var3,
      @NativeType("GLint") int var4,
      @NativeType("GLsizei") int var5,
      @NativeType("GLint") int var6
   ) {
      GL11C.glCopyTexImage1D(var0, var1, var2, var3, var4, var5, var6);
   }

   public static void glCopyTexImage2D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLenum") int var2,
      @NativeType("GLint") int var3,
      @NativeType("GLint") int var4,
      @NativeType("GLsizei") int var5,
      @NativeType("GLsizei") int var6,
      @NativeType("GLint") int var7
   ) {
      GL11C.glCopyTexImage2D(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static void glCopyTexSubImage1D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLint") int var3,
      @NativeType("GLint") int var4,
      @NativeType("GLsizei") int var5
   ) {
      GL11C.glCopyTexSubImage1D(var0, var1, var2, var3, var4, var5);
   }

   public static void glCopyTexSubImage2D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLint") int var3,
      @NativeType("GLint") int var4,
      @NativeType("GLint") int var5,
      @NativeType("GLsizei") int var6,
      @NativeType("GLsizei") int var7
   ) {
      GL11C.glCopyTexSubImage2D(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static void glTexParameteri(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLint") int var2) {
      GL11C.glTexParameteri(var0, var1, var2);
   }

   public static void nglTexParameteriv(int var0, int var1, long var2) {
      GL11C.nglTexParameteriv(var0, var1, var2);
   }

   public static void glTexParameteriv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLint const *") IntBuffer var2) {
      GL11C.glTexParameteriv(var0, var1, var2);
   }

   public static void glTexParameterf(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLfloat") float var2) {
      GL11C.glTexParameterf(var0, var1, var2);
   }

   public static void nglTexParameterfv(int var0, int var1, long var2) {
      GL11C.nglTexParameterfv(var0, var1, var2);
   }

   public static void glTexParameterfv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLfloat const *") FloatBuffer var2) {
      GL11C.glTexParameterfv(var0, var1, var2);
   }

   public static void nglTexSubImage1D(int var0, int var1, int var2, int var3, int var4, int var5, long var6) {
      GL11C.nglTexSubImage1D(var0, var1, var2, var3, var4, var5, var6);
   }

   public static void glTexSubImage1D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLenum") int var4,
      @NativeType("GLenum") int var5,
      @NativeType("void const *") ByteBuffer var6
   ) {
      GL11C.glTexSubImage1D(var0, var1, var2, var3, var4, var5, var6);
   }

   public static void glTexSubImage1D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLenum") int var4,
      @NativeType("GLenum") int var5,
      @NativeType("void const *") long var6
   ) {
      GL11C.glTexSubImage1D(var0, var1, var2, var3, var4, var5, var6);
   }

   public static void glTexSubImage1D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLenum") int var4,
      @NativeType("GLenum") int var5,
      @NativeType("void const *") ShortBuffer var6
   ) {
      GL11C.glTexSubImage1D(var0, var1, var2, var3, var4, var5, var6);
   }

   public static void glTexSubImage1D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLenum") int var4,
      @NativeType("GLenum") int var5,
      @NativeType("void const *") IntBuffer var6
   ) {
      GL11C.glTexSubImage1D(var0, var1, var2, var3, var4, var5, var6);
   }

   public static void glTexSubImage1D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLenum") int var4,
      @NativeType("GLenum") int var5,
      @NativeType("void const *") FloatBuffer var6
   ) {
      GL11C.glTexSubImage1D(var0, var1, var2, var3, var4, var5, var6);
   }

   public static void glTexSubImage1D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLenum") int var4,
      @NativeType("GLenum") int var5,
      @NativeType("void const *") DoubleBuffer var6
   ) {
      GL11C.glTexSubImage1D(var0, var1, var2, var3, var4, var5, var6);
   }

   public static void nglTexSubImage2D(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, long var8) {
      GL11C.nglTexSubImage2D(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static void glTexSubImage2D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLint") int var3,
      @NativeType("GLsizei") int var4,
      @NativeType("GLsizei") int var5,
      @NativeType("GLenum") int var6,
      @NativeType("GLenum") int var7,
      @NativeType("void const *") ByteBuffer var8
   ) {
      GL11C.glTexSubImage2D(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static void glTexSubImage2D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLint") int var3,
      @NativeType("GLsizei") int var4,
      @NativeType("GLsizei") int var5,
      @NativeType("GLenum") int var6,
      @NativeType("GLenum") int var7,
      @NativeType("void const *") long var8
   ) {
      GL11C.glTexSubImage2D(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static void glTexSubImage2D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLint") int var3,
      @NativeType("GLsizei") int var4,
      @NativeType("GLsizei") int var5,
      @NativeType("GLenum") int var6,
      @NativeType("GLenum") int var7,
      @NativeType("void const *") ShortBuffer var8
   ) {
      GL11C.glTexSubImage2D(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static void glTexSubImage2D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLint") int var3,
      @NativeType("GLsizei") int var4,
      @NativeType("GLsizei") int var5,
      @NativeType("GLenum") int var6,
      @NativeType("GLenum") int var7,
      @NativeType("void const *") IntBuffer var8
   ) {
      GL11C.glTexSubImage2D(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static void glTexSubImage2D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLint") int var3,
      @NativeType("GLsizei") int var4,
      @NativeType("GLsizei") int var5,
      @NativeType("GLenum") int var6,
      @NativeType("GLenum") int var7,
      @NativeType("void const *") FloatBuffer var8
   ) {
      GL11C.glTexSubImage2D(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static void glTexSubImage2D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLint") int var3,
      @NativeType("GLsizei") int var4,
      @NativeType("GLsizei") int var5,
      @NativeType("GLenum") int var6,
      @NativeType("GLenum") int var7,
      @NativeType("void const *") DoubleBuffer var8
   ) {
      GL11C.glTexSubImage2D(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static native void glTranslatef(@NativeType("GLfloat") float var0, @NativeType("GLfloat") float var1, @NativeType("GLfloat") float var2);

   public static native void glTranslated(@NativeType("GLdouble") double var0, @NativeType("GLdouble") double var2, @NativeType("GLdouble") double var4);

   public static native void glVertex2f(@NativeType("GLfloat") float var0, @NativeType("GLfloat") float var1);

   public static native void glVertex2s(@NativeType("GLshort") short var0, @NativeType("GLshort") short var1);

   public static native void glVertex2i(@NativeType("GLint") int var0, @NativeType("GLint") int var1);

   public static native void glVertex2d(@NativeType("GLdouble") double var0, @NativeType("GLdouble") double var2);

   public static native void nglVertex2fv(long var0);

   public static void glVertex2fv(@NativeType("GLfloat const *") FloatBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 2);
      }

      nglVertex2fv(MemoryUtil.memAddress(var0));
   }

   public static native void nglVertex2sv(long var0);

   public static void glVertex2sv(@NativeType("GLshort const *") ShortBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 2);
      }

      nglVertex2sv(MemoryUtil.memAddress(var0));
   }

   public static native void nglVertex2iv(long var0);

   public static void glVertex2iv(@NativeType("GLint const *") IntBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 2);
      }

      nglVertex2iv(MemoryUtil.memAddress(var0));
   }

   public static native void nglVertex2dv(long var0);

   public static void glVertex2dv(@NativeType("GLdouble const *") DoubleBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 2);
      }

      nglVertex2dv(MemoryUtil.memAddress(var0));
   }

   public static native void glVertex3f(@NativeType("GLfloat") float var0, @NativeType("GLfloat") float var1, @NativeType("GLfloat") float var2);

   public static native void glVertex3s(@NativeType("GLshort") short var0, @NativeType("GLshort") short var1, @NativeType("GLshort") short var2);

   public static native void glVertex3i(@NativeType("GLint") int var0, @NativeType("GLint") int var1, @NativeType("GLint") int var2);

   public static native void glVertex3d(@NativeType("GLdouble") double var0, @NativeType("GLdouble") double var2, @NativeType("GLdouble") double var4);

   public static native void nglVertex3fv(long var0);

   public static void glVertex3fv(@NativeType("GLfloat const *") FloatBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 3);
      }

      nglVertex3fv(MemoryUtil.memAddress(var0));
   }

   public static native void nglVertex3sv(long var0);

   public static void glVertex3sv(@NativeType("GLshort const *") ShortBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 3);
      }

      nglVertex3sv(MemoryUtil.memAddress(var0));
   }

   public static native void nglVertex3iv(long var0);

   public static void glVertex3iv(@NativeType("GLint const *") IntBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 3);
      }

      nglVertex3iv(MemoryUtil.memAddress(var0));
   }

   public static native void nglVertex3dv(long var0);

   public static void glVertex3dv(@NativeType("GLdouble const *") DoubleBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 3);
      }

      nglVertex3dv(MemoryUtil.memAddress(var0));
   }

   public static native void glVertex4f(
      @NativeType("GLfloat") float var0, @NativeType("GLfloat") float var1, @NativeType("GLfloat") float var2, @NativeType("GLfloat") float var3
   );

   public static native void glVertex4s(
      @NativeType("GLshort") short var0, @NativeType("GLshort") short var1, @NativeType("GLshort") short var2, @NativeType("GLshort") short var3
   );

   public static native void glVertex4i(
      @NativeType("GLint") int var0, @NativeType("GLint") int var1, @NativeType("GLint") int var2, @NativeType("GLint") int var3
   );

   public static native void glVertex4d(
      @NativeType("GLdouble") double var0, @NativeType("GLdouble") double var2, @NativeType("GLdouble") double var4, @NativeType("GLdouble") double var6
   );

   public static native void nglVertex4fv(long var0);

   public static void glVertex4fv(@NativeType("GLfloat const *") FloatBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 4);
      }

      nglVertex4fv(MemoryUtil.memAddress(var0));
   }

   public static native void nglVertex4sv(long var0);

   public static void glVertex4sv(@NativeType("GLshort const *") ShortBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 4);
      }

      nglVertex4sv(MemoryUtil.memAddress(var0));
   }

   public static native void nglVertex4iv(long var0);

   public static void glVertex4iv(@NativeType("GLint const *") IntBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 4);
      }

      nglVertex4iv(MemoryUtil.memAddress(var0));
   }

   public static native void nglVertex4dv(long var0);

   public static void glVertex4dv(@NativeType("GLdouble const *") DoubleBuffer var0) {
      if (Checks.CHECKS) {
         Checks.check(var0, 4);
      }

      nglVertex4dv(MemoryUtil.memAddress(var0));
   }

   public static native void nglVertexPointer(int var0, int var1, int var2, long var3);

   public static void glVertexPointer(
      @NativeType("GLint") int var0, @NativeType("GLenum") int var1, @NativeType("GLsizei") int var2, @NativeType("void const *") ByteBuffer var3
   ) {
      nglVertexPointer(var0, var1, var2, MemoryUtil.memAddress(var3));
   }

   public static void glVertexPointer(
      @NativeType("GLint") int var0, @NativeType("GLenum") int var1, @NativeType("GLsizei") int var2, @NativeType("void const *") long var3
   ) {
      nglVertexPointer(var0, var1, var2, var3);
   }

   public static void glVertexPointer(
      @NativeType("GLint") int var0, @NativeType("GLenum") int var1, @NativeType("GLsizei") int var2, @NativeType("void const *") ShortBuffer var3
   ) {
      nglVertexPointer(var0, var1, var2, MemoryUtil.memAddress(var3));
   }

   public static void glVertexPointer(
      @NativeType("GLint") int var0, @NativeType("GLenum") int var1, @NativeType("GLsizei") int var2, @NativeType("void const *") IntBuffer var3
   ) {
      nglVertexPointer(var0, var1, var2, MemoryUtil.memAddress(var3));
   }

   public static void glVertexPointer(
      @NativeType("GLint") int var0, @NativeType("GLenum") int var1, @NativeType("GLsizei") int var2, @NativeType("void const *") FloatBuffer var3
   ) {
      nglVertexPointer(var0, var1, var2, MemoryUtil.memAddress(var3));
   }

   public static void glViewport(@NativeType("GLint") int var0, @NativeType("GLint") int var1, @NativeType("GLsizei") int var2, @NativeType("GLsizei") int var3) {
      GL11C.glViewport(var0, var1, var2, var3);
   }

   @NativeType("GLboolean")
   public static boolean glAreTexturesResident(@NativeType("GLuint const *") int[] var0, @NativeType("GLboolean *") ByteBuffer var1) {
      long var2 = GL.getICD().glAreTexturesResident;
      if (Checks.CHECKS) {
         Checks.check(var2);
         Checks.check(var1, var0.length);
      }

      return JNI.callPPZ(var0.length, var0, MemoryUtil.memAddress(var1), var2);
   }

   public static void glClipPlane(@NativeType("GLenum") int var0, @NativeType("GLdouble const *") double[] var1) {
      long var2 = GL.getICD().glClipPlane;
      if (Checks.CHECKS) {
         Checks.check(var2);
         Checks.check(var1, 4);
      }

      JNI.callPV(var0, var1, var2);
   }

   public static void glColor3sv(@NativeType("GLshort const *") short[] var0) {
      long var1 = GL.getICD().glColor3sv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 3);
      }

      JNI.callPV(var0, var1);
   }

   public static void glColor3iv(@NativeType("GLint const *") int[] var0) {
      long var1 = GL.getICD().glColor3iv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 3);
      }

      JNI.callPV(var0, var1);
   }

   public static void glColor3fv(@NativeType("GLfloat const *") float[] var0) {
      long var1 = GL.getICD().glColor3fv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 3);
      }

      JNI.callPV(var0, var1);
   }

   public static void glColor3dv(@NativeType("GLdouble const *") double[] var0) {
      long var1 = GL.getICD().glColor3dv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 3);
      }

      JNI.callPV(var0, var1);
   }

   public static void glColor3usv(@NativeType("GLushort const *") short[] var0) {
      long var1 = GL.getICD().glColor3usv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 3);
      }

      JNI.callPV(var0, var1);
   }

   public static void glColor3uiv(@NativeType("GLuint const *") int[] var0) {
      long var1 = GL.getICD().glColor3uiv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 3);
      }

      JNI.callPV(var0, var1);
   }

   public static void glColor4sv(@NativeType("GLshort const *") short[] var0) {
      long var1 = GL.getICD().glColor4sv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 4);
      }

      JNI.callPV(var0, var1);
   }

   public static void glColor4iv(@NativeType("GLint const *") int[] var0) {
      long var1 = GL.getICD().glColor4iv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 4);
      }

      JNI.callPV(var0, var1);
   }

   public static void glColor4fv(@NativeType("GLfloat const *") float[] var0) {
      long var1 = GL.getICD().glColor4fv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 4);
      }

      JNI.callPV(var0, var1);
   }

   public static void glColor4dv(@NativeType("GLdouble const *") double[] var0) {
      long var1 = GL.getICD().glColor4dv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 4);
      }

      JNI.callPV(var0, var1);
   }

   public static void glColor4usv(@NativeType("GLushort const *") short[] var0) {
      long var1 = GL.getICD().glColor4usv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 4);
      }

      JNI.callPV(var0, var1);
   }

   public static void glColor4uiv(@NativeType("GLuint const *") int[] var0) {
      long var1 = GL.getICD().glColor4uiv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 4);
      }

      JNI.callPV(var0, var1);
   }

   public static void glDrawPixels(
      @NativeType("GLsizei") int var0,
      @NativeType("GLsizei") int var1,
      @NativeType("GLenum") int var2,
      @NativeType("GLenum") int var3,
      @NativeType("void const *") short[] var4
   ) {
      long var5 = GL.getICD().glDrawPixels;
      if (Checks.CHECKS) {
         Checks.check(var5);
      }

      JNI.callPV(var0, var1, var2, var3, var4, var5);
   }

   public static void glDrawPixels(
      @NativeType("GLsizei") int var0,
      @NativeType("GLsizei") int var1,
      @NativeType("GLenum") int var2,
      @NativeType("GLenum") int var3,
      @NativeType("void const *") int[] var4
   ) {
      long var5 = GL.getICD().glDrawPixels;
      if (Checks.CHECKS) {
         Checks.check(var5);
      }

      JNI.callPV(var0, var1, var2, var3, var4, var5);
   }

   public static void glDrawPixels(
      @NativeType("GLsizei") int var0,
      @NativeType("GLsizei") int var1,
      @NativeType("GLenum") int var2,
      @NativeType("GLenum") int var3,
      @NativeType("void const *") float[] var4
   ) {
      long var5 = GL.getICD().glDrawPixels;
      if (Checks.CHECKS) {
         Checks.check(var5);
      }

      JNI.callPV(var0, var1, var2, var3, var4, var5);
   }

   public static void glEvalCoord1fv(@NativeType("GLfloat const *") float[] var0) {
      long var1 = GL.getICD().glEvalCoord1fv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 1);
      }

      JNI.callPV(var0, var1);
   }

   public static void glEvalCoord1dv(@NativeType("GLdouble const *") double[] var0) {
      long var1 = GL.getICD().glEvalCoord1dv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 1);
      }

      JNI.callPV(var0, var1);
   }

   public static void glEvalCoord2fv(@NativeType("GLfloat const *") float[] var0) {
      long var1 = GL.getICD().glEvalCoord2fv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 2);
      }

      JNI.callPV(var0, var1);
   }

   public static void glEvalCoord2dv(@NativeType("GLdouble const *") double[] var0) {
      long var1 = GL.getICD().glEvalCoord2dv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 2);
      }

      JNI.callPV(var0, var1);
   }

   public static void glFeedbackBuffer(@NativeType("GLenum") int var0, @NativeType("GLfloat *") float[] var1) {
      long var2 = GL.getICD().glFeedbackBuffer;
      if (Checks.CHECKS) {
         Checks.check(var2);
      }

      JNI.callPV(var1.length, var0, var1, var2);
   }

   public static void glFogiv(@NativeType("GLenum") int var0, @NativeType("GLint const *") int[] var1) {
      long var2 = GL.getICD().glFogiv;
      if (Checks.CHECKS) {
         Checks.check(var2);
         Checks.check(var1, 1);
      }

      JNI.callPV(var0, var1, var2);
   }

   public static void glFogfv(@NativeType("GLenum") int var0, @NativeType("GLfloat const *") float[] var1) {
      long var2 = GL.getICD().glFogfv;
      if (Checks.CHECKS) {
         Checks.check(var2);
         Checks.check(var1, 1);
      }

      JNI.callPV(var0, var1, var2);
   }

   public static void glGenTextures(@NativeType("GLuint *") int[] var0) {
      GL11C.glGenTextures(var0);
   }

   public static void glDeleteTextures(@NativeType("GLuint const *") int[] var0) {
      GL11C.glDeleteTextures(var0);
   }

   public static void glGetClipPlane(@NativeType("GLenum") int var0, @NativeType("GLdouble *") double[] var1) {
      long var2 = GL.getICD().glGetClipPlane;
      if (Checks.CHECKS) {
         Checks.check(var2);
         Checks.check(var1, 4);
      }

      JNI.callPV(var0, var1, var2);
   }

   public static void glGetFloatv(@NativeType("GLenum") int var0, @NativeType("GLfloat *") float[] var1) {
      GL11C.glGetFloatv(var0, var1);
   }

   public static void glGetIntegerv(@NativeType("GLenum") int var0, @NativeType("GLint *") int[] var1) {
      GL11C.glGetIntegerv(var0, var1);
   }

   public static void glGetDoublev(@NativeType("GLenum") int var0, @NativeType("GLdouble *") double[] var1) {
      GL11C.glGetDoublev(var0, var1);
   }

   public static void glGetLightiv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLint *") int[] var2) {
      long var3 = GL.getICD().glGetLightiv;
      if (Checks.CHECKS) {
         Checks.check(var3);
         Checks.check(var2, 4);
      }

      JNI.callPV(var0, var1, var2, var3);
   }

   public static void glGetLightfv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLfloat *") float[] var2) {
      long var3 = GL.getICD().glGetLightfv;
      if (Checks.CHECKS) {
         Checks.check(var3);
         Checks.check(var2, 4);
      }

      JNI.callPV(var0, var1, var2, var3);
   }

   public static void glGetMapiv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLint *") int[] var2) {
      long var3 = GL.getICD().glGetMapiv;
      if (Checks.CHECKS) {
         Checks.check(var3);
         Checks.check(var2, 4);
      }

      JNI.callPV(var0, var1, var2, var3);
   }

   public static void glGetMapfv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLfloat *") float[] var2) {
      long var3 = GL.getICD().glGetMapfv;
      if (Checks.CHECKS) {
         Checks.check(var3);
         Checks.check(var2, 4);
      }

      JNI.callPV(var0, var1, var2, var3);
   }

   public static void glGetMapdv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLdouble *") double[] var2) {
      long var3 = GL.getICD().glGetMapdv;
      if (Checks.CHECKS) {
         Checks.check(var3);
         Checks.check(var2, 4);
      }

      JNI.callPV(var0, var1, var2, var3);
   }

   public static void glGetMaterialiv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLint *") int[] var2) {
      long var3 = GL.getICD().glGetMaterialiv;
      if (Checks.CHECKS) {
         Checks.check(var3);
         Checks.check(var2, 1);
      }

      JNI.callPV(var0, var1, var2, var3);
   }

   public static void glGetMaterialfv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLfloat *") float[] var2) {
      long var3 = GL.getICD().glGetMaterialfv;
      if (Checks.CHECKS) {
         Checks.check(var3);
         Checks.check(var2, 1);
      }

      JNI.callPV(var0, var1, var2, var3);
   }

   public static void glGetPixelMapfv(@NativeType("GLenum") int var0, @NativeType("GLfloat *") float[] var1) {
      long var2 = GL.getICD().glGetPixelMapfv;
      if (Checks.CHECKS) {
         Checks.check(var2);
         Checks.check(var1, 32);
      }

      JNI.callPV(var0, var1, var2);
   }

   public static void glGetPixelMapusv(@NativeType("GLenum") int var0, @NativeType("GLushort *") short[] var1) {
      long var2 = GL.getICD().glGetPixelMapusv;
      if (Checks.CHECKS) {
         Checks.check(var2);
         Checks.check(var1, 32);
      }

      JNI.callPV(var0, var1, var2);
   }

   public static void glGetPixelMapuiv(@NativeType("GLenum") int var0, @NativeType("GLuint *") int[] var1) {
      long var2 = GL.getICD().glGetPixelMapuiv;
      if (Checks.CHECKS) {
         Checks.check(var2);
         Checks.check(var1, 32);
      }

      JNI.callPV(var0, var1, var2);
   }

   public static void glGetTexEnviv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLint *") int[] var2) {
      long var3 = GL.getICD().glGetTexEnviv;
      if (Checks.CHECKS) {
         Checks.check(var3);
         Checks.check(var2, 1);
      }

      JNI.callPV(var0, var1, var2, var3);
   }

   public static void glGetTexEnvfv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLfloat *") float[] var2) {
      long var3 = GL.getICD().glGetTexEnvfv;
      if (Checks.CHECKS) {
         Checks.check(var3);
         Checks.check(var2, 1);
      }

      JNI.callPV(var0, var1, var2, var3);
   }

   public static void glGetTexGeniv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLint *") int[] var2) {
      long var3 = GL.getICD().glGetTexGeniv;
      if (Checks.CHECKS) {
         Checks.check(var3);
         Checks.check(var2, 1);
      }

      JNI.callPV(var0, var1, var2, var3);
   }

   public static void glGetTexGenfv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLfloat *") float[] var2) {
      long var3 = GL.getICD().glGetTexGenfv;
      if (Checks.CHECKS) {
         Checks.check(var3);
         Checks.check(var2, 4);
      }

      JNI.callPV(var0, var1, var2, var3);
   }

   public static void glGetTexGendv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLdouble *") double[] var2) {
      long var3 = GL.getICD().glGetTexGendv;
      if (Checks.CHECKS) {
         Checks.check(var3);
         Checks.check(var2, 4);
      }

      JNI.callPV(var0, var1, var2, var3);
   }

   public static void glGetTexImage(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLenum") int var2,
      @NativeType("GLenum") int var3,
      @NativeType("void *") short[] var4
   ) {
      GL11C.glGetTexImage(var0, var1, var2, var3, var4);
   }

   public static void glGetTexImage(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLenum") int var2,
      @NativeType("GLenum") int var3,
      @NativeType("void *") int[] var4
   ) {
      GL11C.glGetTexImage(var0, var1, var2, var3, var4);
   }

   public static void glGetTexImage(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLenum") int var2,
      @NativeType("GLenum") int var3,
      @NativeType("void *") float[] var4
   ) {
      GL11C.glGetTexImage(var0, var1, var2, var3, var4);
   }

   public static void glGetTexImage(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLenum") int var2,
      @NativeType("GLenum") int var3,
      @NativeType("void *") double[] var4
   ) {
      GL11C.glGetTexImage(var0, var1, var2, var3, var4);
   }

   public static void glGetTexLevelParameteriv(
      @NativeType("GLenum") int var0, @NativeType("GLint") int var1, @NativeType("GLenum") int var2, @NativeType("GLint *") int[] var3
   ) {
      GL11C.glGetTexLevelParameteriv(var0, var1, var2, var3);
   }

   public static void glGetTexLevelParameterfv(
      @NativeType("GLenum") int var0, @NativeType("GLint") int var1, @NativeType("GLenum") int var2, @NativeType("GLfloat *") float[] var3
   ) {
      GL11C.glGetTexLevelParameterfv(var0, var1, var2, var3);
   }

   public static void glGetTexParameteriv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLint *") int[] var2) {
      GL11C.glGetTexParameteriv(var0, var1, var2);
   }

   public static void glGetTexParameterfv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLfloat *") float[] var2) {
      GL11C.glGetTexParameterfv(var0, var1, var2);
   }

   public static void glIndexiv(@NativeType("GLint const *") int[] var0) {
      long var1 = GL.getICD().glIndexiv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 1);
      }

      JNI.callPV(var0, var1);
   }

   public static void glIndexsv(@NativeType("GLshort const *") short[] var0) {
      long var1 = GL.getICD().glIndexsv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 1);
      }

      JNI.callPV(var0, var1);
   }

   public static void glIndexfv(@NativeType("GLfloat const *") float[] var0) {
      long var1 = GL.getICD().glIndexfv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 1);
      }

      JNI.callPV(var0, var1);
   }

   public static void glIndexdv(@NativeType("GLdouble const *") double[] var0) {
      long var1 = GL.getICD().glIndexdv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 1);
      }

      JNI.callPV(var0, var1);
   }

   public static void glInterleavedArrays(@NativeType("GLenum") int var0, @NativeType("GLsizei") int var1, @NativeType("void const *") short[] var2) {
      long var3 = GL.getICD().glInterleavedArrays;
      if (Checks.CHECKS) {
         Checks.check(var3);
      }

      JNI.callPV(var0, var1, var2, var3);
   }

   public static void glInterleavedArrays(@NativeType("GLenum") int var0, @NativeType("GLsizei") int var1, @NativeType("void const *") int[] var2) {
      long var3 = GL.getICD().glInterleavedArrays;
      if (Checks.CHECKS) {
         Checks.check(var3);
      }

      JNI.callPV(var0, var1, var2, var3);
   }

   public static void glInterleavedArrays(@NativeType("GLenum") int var0, @NativeType("GLsizei") int var1, @NativeType("void const *") float[] var2) {
      long var3 = GL.getICD().glInterleavedArrays;
      if (Checks.CHECKS) {
         Checks.check(var3);
      }

      JNI.callPV(var0, var1, var2, var3);
   }

   public static void glInterleavedArrays(@NativeType("GLenum") int var0, @NativeType("GLsizei") int var1, @NativeType("void const *") double[] var2) {
      long var3 = GL.getICD().glInterleavedArrays;
      if (Checks.CHECKS) {
         Checks.check(var3);
      }

      JNI.callPV(var0, var1, var2, var3);
   }

   public static void glLightModeliv(@NativeType("GLenum") int var0, @NativeType("GLint const *") int[] var1) {
      long var2 = GL.getICD().glLightModeliv;
      if (Checks.CHECKS) {
         Checks.check(var2);
         Checks.check(var1, 4);
      }

      JNI.callPV(var0, var1, var2);
   }

   public static void glLightModelfv(@NativeType("GLenum") int var0, @NativeType("GLfloat const *") float[] var1) {
      long var2 = GL.getICD().glLightModelfv;
      if (Checks.CHECKS) {
         Checks.check(var2);
         Checks.check(var1, 4);
      }

      JNI.callPV(var0, var1, var2);
   }

   public static void glLightiv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLint const *") int[] var2) {
      long var3 = GL.getICD().glLightiv;
      if (Checks.CHECKS) {
         Checks.check(var3);
         Checks.check(var2, 4);
      }

      JNI.callPV(var0, var1, var2, var3);
   }

   public static void glLightfv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLfloat const *") float[] var2) {
      long var3 = GL.getICD().glLightfv;
      if (Checks.CHECKS) {
         Checks.check(var3);
         Checks.check(var2, 4);
      }

      JNI.callPV(var0, var1, var2, var3);
   }

   public static void glLoadMatrixf(@NativeType("GLfloat const *") float[] var0) {
      long var1 = GL.getICD().glLoadMatrixf;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 16);
      }

      JNI.callPV(var0, var1);
   }

   public static void glLoadMatrixd(@NativeType("GLdouble const *") double[] var0) {
      long var1 = GL.getICD().glLoadMatrixd;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 16);
      }

      JNI.callPV(var0, var1);
   }

   public static void glMap1f(
      @NativeType("GLenum") int var0,
      @NativeType("GLfloat") float var1,
      @NativeType("GLfloat") float var2,
      @NativeType("GLint") int var3,
      @NativeType("GLint") int var4,
      @NativeType("GLfloat const *") float[] var5
   ) {
      long var6 = GL.getICD().glMap1f;
      if (Checks.CHECKS) {
         Checks.check(var6);
         Checks.check(var5, var4 * var3);
      }

      JNI.callPV(var0, var1, var2, var3, var4, var5, var6);
   }

   public static void glMap1d(
      @NativeType("GLenum") int var0,
      @NativeType("GLdouble") double var1,
      @NativeType("GLdouble") double var3,
      @NativeType("GLint") int var5,
      @NativeType("GLint") int var6,
      @NativeType("GLdouble const *") double[] var7
   ) {
      long var8 = GL.getICD().glMap1d;
      if (Checks.CHECKS) {
         Checks.check(var8);
         Checks.check(var7, var5 * var6);
      }

      JNI.callPV(var0, var1, var3, var5, var6, var7, var8);
   }

   public static void glMap2f(
      @NativeType("GLenum") int var0,
      @NativeType("GLfloat") float var1,
      @NativeType("GLfloat") float var2,
      @NativeType("GLint") int var3,
      @NativeType("GLint") int var4,
      @NativeType("GLfloat") float var5,
      @NativeType("GLfloat") float var6,
      @NativeType("GLint") int var7,
      @NativeType("GLint") int var8,
      @NativeType("GLfloat const *") float[] var9
   ) {
      long var10 = GL.getICD().glMap2f;
      if (Checks.CHECKS) {
         Checks.check(var10);
         Checks.check(var9, var3 * var4 * var7 * var8);
      }

      JNI.callPV(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   public static void glMap2d(
      @NativeType("GLenum") int var0,
      @NativeType("GLdouble") double var1,
      @NativeType("GLdouble") double var3,
      @NativeType("GLint") int var5,
      @NativeType("GLint") int var6,
      @NativeType("GLdouble") double var7,
      @NativeType("GLdouble") double var9,
      @NativeType("GLint") int var11,
      @NativeType("GLint") int var12,
      @NativeType("GLdouble const *") double[] var13
   ) {
      long var14 = GL.getICD().glMap2d;
      if (Checks.CHECKS) {
         Checks.check(var14);
         Checks.check(var13, var5 * var6 * var11 * var12);
      }

      JNI.callPV(var0, var1, var3, var5, var6, var7, var9, var11, var12, var13, var14);
   }

   public static void glMaterialiv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLint const *") int[] var2) {
      long var3 = GL.getICD().glMaterialiv;
      if (Checks.CHECKS) {
         Checks.check(var3);
         Checks.check(var2, 4);
      }

      JNI.callPV(var0, var1, var2, var3);
   }

   public static void glMaterialfv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLfloat const *") float[] var2) {
      long var3 = GL.getICD().glMaterialfv;
      if (Checks.CHECKS) {
         Checks.check(var3);
         Checks.check(var2, 4);
      }

      JNI.callPV(var0, var1, var2, var3);
   }

   public static void glMultMatrixf(@NativeType("GLfloat const *") float[] var0) {
      long var1 = GL.getICD().glMultMatrixf;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 16);
      }

      JNI.callPV(var0, var1);
   }

   public static void glMultMatrixd(@NativeType("GLdouble const *") double[] var0) {
      long var1 = GL.getICD().glMultMatrixd;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 16);
      }

      JNI.callPV(var0, var1);
   }

   public static void glNormal3fv(@NativeType("GLfloat const *") float[] var0) {
      long var1 = GL.getICD().glNormal3fv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 3);
      }

      JNI.callPV(var0, var1);
   }

   public static void glNormal3sv(@NativeType("GLshort const *") short[] var0) {
      long var1 = GL.getICD().glNormal3sv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 3);
      }

      JNI.callPV(var0, var1);
   }

   public static void glNormal3iv(@NativeType("GLint const *") int[] var0) {
      long var1 = GL.getICD().glNormal3iv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 3);
      }

      JNI.callPV(var0, var1);
   }

   public static void glNormal3dv(@NativeType("GLdouble const *") double[] var0) {
      long var1 = GL.getICD().glNormal3dv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 3);
      }

      JNI.callPV(var0, var1);
   }

   public static void glPixelMapfv(@NativeType("GLenum") int var0, @NativeType("GLfloat const *") float[] var1) {
      long var2 = GL.getICD().glPixelMapfv;
      if (Checks.CHECKS) {
         Checks.check(var2);
      }

      JNI.callPV(var0, var1.length, var1, var2);
   }

   public static void glPixelMapusv(@NativeType("GLenum") int var0, @NativeType("GLushort const *") short[] var1) {
      long var2 = GL.getICD().glPixelMapusv;
      if (Checks.CHECKS) {
         Checks.check(var2);
      }

      JNI.callPV(var0, var1.length, var1, var2);
   }

   public static void glPixelMapuiv(@NativeType("GLenum") int var0, @NativeType("GLuint const *") int[] var1) {
      long var2 = GL.getICD().glPixelMapuiv;
      if (Checks.CHECKS) {
         Checks.check(var2);
      }

      JNI.callPV(var0, var1.length, var1, var2);
   }

   public static void glPrioritizeTextures(@NativeType("GLuint const *") int[] var0, @NativeType("GLfloat const *") float[] var1) {
      long var2 = GL.getICD().glPrioritizeTextures;
      if (Checks.CHECKS) {
         Checks.check(var2);
         Checks.check(var1, var0.length);
      }

      JNI.callPPV(var0.length, var0, var1, var2);
   }

   public static void glRasterPos2iv(@NativeType("GLint const *") int[] var0) {
      long var1 = GL.getICD().glRasterPos2iv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 2);
      }

      JNI.callPV(var0, var1);
   }

   public static void glRasterPos2sv(@NativeType("GLshort const *") short[] var0) {
      long var1 = GL.getICD().glRasterPos2sv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 2);
      }

      JNI.callPV(var0, var1);
   }

   public static void glRasterPos2fv(@NativeType("GLfloat const *") float[] var0) {
      long var1 = GL.getICD().glRasterPos2fv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 2);
      }

      JNI.callPV(var0, var1);
   }

   public static void glRasterPos2dv(@NativeType("GLdouble const *") double[] var0) {
      long var1 = GL.getICD().glRasterPos2dv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 2);
      }

      JNI.callPV(var0, var1);
   }

   public static void glRasterPos3iv(@NativeType("GLint const *") int[] var0) {
      long var1 = GL.getICD().glRasterPos3iv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 3);
      }

      JNI.callPV(var0, var1);
   }

   public static void glRasterPos3sv(@NativeType("GLshort const *") short[] var0) {
      long var1 = GL.getICD().glRasterPos3sv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 3);
      }

      JNI.callPV(var0, var1);
   }

   public static void glRasterPos3fv(@NativeType("GLfloat const *") float[] var0) {
      long var1 = GL.getICD().glRasterPos3fv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 3);
      }

      JNI.callPV(var0, var1);
   }

   public static void glRasterPos3dv(@NativeType("GLdouble const *") double[] var0) {
      long var1 = GL.getICD().glRasterPos3dv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 3);
      }

      JNI.callPV(var0, var1);
   }

   public static void glRasterPos4iv(@NativeType("GLint const *") int[] var0) {
      long var1 = GL.getICD().glRasterPos4iv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 4);
      }

      JNI.callPV(var0, var1);
   }

   public static void glRasterPos4sv(@NativeType("GLshort const *") short[] var0) {
      long var1 = GL.getICD().glRasterPos4sv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 4);
      }

      JNI.callPV(var0, var1);
   }

   public static void glRasterPos4fv(@NativeType("GLfloat const *") float[] var0) {
      long var1 = GL.getICD().glRasterPos4fv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 4);
      }

      JNI.callPV(var0, var1);
   }

   public static void glRasterPos4dv(@NativeType("GLdouble const *") double[] var0) {
      long var1 = GL.getICD().glRasterPos4dv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 4);
      }

      JNI.callPV(var0, var1);
   }

   public static void glReadPixels(
      @NativeType("GLint") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLsizei") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLenum") int var4,
      @NativeType("GLenum") int var5,
      @NativeType("void *") short[] var6
   ) {
      GL11C.glReadPixels(var0, var1, var2, var3, var4, var5, var6);
   }

   public static void glReadPixels(
      @NativeType("GLint") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLsizei") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLenum") int var4,
      @NativeType("GLenum") int var5,
      @NativeType("void *") int[] var6
   ) {
      GL11C.glReadPixels(var0, var1, var2, var3, var4, var5, var6);
   }

   public static void glReadPixels(
      @NativeType("GLint") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLsizei") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLenum") int var4,
      @NativeType("GLenum") int var5,
      @NativeType("void *") float[] var6
   ) {
      GL11C.glReadPixels(var0, var1, var2, var3, var4, var5, var6);
   }

   public static void glRectiv(@NativeType("GLint const *") int[] var0, @NativeType("GLint const *") int[] var1) {
      long var2 = GL.getICD().glRectiv;
      if (Checks.CHECKS) {
         Checks.check(var2);
         Checks.check(var0, 2);
         Checks.check(var1, 2);
      }

      JNI.callPPV(var0, var1, var2);
   }

   public static void glRectsv(@NativeType("GLshort const *") short[] var0, @NativeType("GLshort const *") short[] var1) {
      long var2 = GL.getICD().glRectsv;
      if (Checks.CHECKS) {
         Checks.check(var2);
         Checks.check(var0, 2);
         Checks.check(var1, 2);
      }

      JNI.callPPV(var0, var1, var2);
   }

   public static void glRectfv(@NativeType("GLfloat const *") float[] var0, @NativeType("GLfloat const *") float[] var1) {
      long var2 = GL.getICD().glRectfv;
      if (Checks.CHECKS) {
         Checks.check(var2);
         Checks.check(var0, 2);
         Checks.check(var1, 2);
      }

      JNI.callPPV(var0, var1, var2);
   }

   public static void glRectdv(@NativeType("GLdouble const *") double[] var0, @NativeType("GLdouble const *") double[] var1) {
      long var2 = GL.getICD().glRectdv;
      if (Checks.CHECKS) {
         Checks.check(var2);
         Checks.check(var0, 2);
         Checks.check(var1, 2);
      }

      JNI.callPPV(var0, var1, var2);
   }

   public static void glSelectBuffer(@NativeType("GLuint *") int[] var0) {
      long var1 = GL.getICD().glSelectBuffer;
      if (Checks.CHECKS) {
         Checks.check(var1);
      }

      JNI.callPV(var0.length, var0, var1);
   }

   public static void glTexCoord1fv(@NativeType("GLfloat const *") float[] var0) {
      long var1 = GL.getICD().glTexCoord1fv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 1);
      }

      JNI.callPV(var0, var1);
   }

   public static void glTexCoord1sv(@NativeType("GLshort const *") short[] var0) {
      long var1 = GL.getICD().glTexCoord1sv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 1);
      }

      JNI.callPV(var0, var1);
   }

   public static void glTexCoord1iv(@NativeType("GLint const *") int[] var0) {
      long var1 = GL.getICD().glTexCoord1iv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 1);
      }

      JNI.callPV(var0, var1);
   }

   public static void glTexCoord1dv(@NativeType("GLdouble const *") double[] var0) {
      long var1 = GL.getICD().glTexCoord1dv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 1);
      }

      JNI.callPV(var0, var1);
   }

   public static void glTexCoord2fv(@NativeType("GLfloat const *") float[] var0) {
      long var1 = GL.getICD().glTexCoord2fv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 2);
      }

      JNI.callPV(var0, var1);
   }

   public static void glTexCoord2sv(@NativeType("GLshort const *") short[] var0) {
      long var1 = GL.getICD().glTexCoord2sv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 2);
      }

      JNI.callPV(var0, var1);
   }

   public static void glTexCoord2iv(@NativeType("GLint const *") int[] var0) {
      long var1 = GL.getICD().glTexCoord2iv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 2);
      }

      JNI.callPV(var0, var1);
   }

   public static void glTexCoord2dv(@NativeType("GLdouble const *") double[] var0) {
      long var1 = GL.getICD().glTexCoord2dv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 2);
      }

      JNI.callPV(var0, var1);
   }

   public static void glTexCoord3fv(@NativeType("GLfloat const *") float[] var0) {
      long var1 = GL.getICD().glTexCoord3fv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 3);
      }

      JNI.callPV(var0, var1);
   }

   public static void glTexCoord3sv(@NativeType("GLshort const *") short[] var0) {
      long var1 = GL.getICD().glTexCoord3sv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 3);
      }

      JNI.callPV(var0, var1);
   }

   public static void glTexCoord3iv(@NativeType("GLint const *") int[] var0) {
      long var1 = GL.getICD().glTexCoord3iv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 3);
      }

      JNI.callPV(var0, var1);
   }

   public static void glTexCoord3dv(@NativeType("GLdouble const *") double[] var0) {
      long var1 = GL.getICD().glTexCoord3dv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 3);
      }

      JNI.callPV(var0, var1);
   }

   public static void glTexCoord4fv(@NativeType("GLfloat const *") float[] var0) {
      long var1 = GL.getICD().glTexCoord4fv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 4);
      }

      JNI.callPV(var0, var1);
   }

   public static void glTexCoord4sv(@NativeType("GLshort const *") short[] var0) {
      long var1 = GL.getICD().glTexCoord4sv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 4);
      }

      JNI.callPV(var0, var1);
   }

   public static void glTexCoord4iv(@NativeType("GLint const *") int[] var0) {
      long var1 = GL.getICD().glTexCoord4iv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 4);
      }

      JNI.callPV(var0, var1);
   }

   public static void glTexCoord4dv(@NativeType("GLdouble const *") double[] var0) {
      long var1 = GL.getICD().glTexCoord4dv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 4);
      }

      JNI.callPV(var0, var1);
   }

   public static void glTexEnviv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLint const *") int[] var2) {
      long var3 = GL.getICD().glTexEnviv;
      if (Checks.CHECKS) {
         Checks.check(var3);
         Checks.check(var2, 4);
      }

      JNI.callPV(var0, var1, var2, var3);
   }

   public static void glTexEnvfv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLfloat const *") float[] var2) {
      long var3 = GL.getICD().glTexEnvfv;
      if (Checks.CHECKS) {
         Checks.check(var3);
         Checks.check(var2, 4);
      }

      JNI.callPV(var0, var1, var2, var3);
   }

   public static void glTexGeniv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLint const *") int[] var2) {
      long var3 = GL.getICD().glTexGeniv;
      if (Checks.CHECKS) {
         Checks.check(var3);
         Checks.check(var2, 4);
      }

      JNI.callPV(var0, var1, var2, var3);
   }

   public static void glTexGenfv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLfloat const *") float[] var2) {
      long var3 = GL.getICD().glTexGenfv;
      if (Checks.CHECKS) {
         Checks.check(var3);
         Checks.check(var2, 4);
      }

      JNI.callPV(var0, var1, var2, var3);
   }

   public static void glTexGendv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLdouble const *") double[] var2) {
      long var3 = GL.getICD().glTexGendv;
      if (Checks.CHECKS) {
         Checks.check(var3);
         Checks.check(var2, 4);
      }

      JNI.callPV(var0, var1, var2, var3);
   }

   public static void glTexImage1D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLint") int var4,
      @NativeType("GLenum") int var5,
      @NativeType("GLenum") int var6,
      @Nullable @NativeType("void const *") short[] var7
   ) {
      GL11C.glTexImage1D(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static void glTexImage1D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLint") int var4,
      @NativeType("GLenum") int var5,
      @NativeType("GLenum") int var6,
      @Nullable @NativeType("void const *") int[] var7
   ) {
      GL11C.glTexImage1D(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static void glTexImage1D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLint") int var4,
      @NativeType("GLenum") int var5,
      @NativeType("GLenum") int var6,
      @Nullable @NativeType("void const *") float[] var7
   ) {
      GL11C.glTexImage1D(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static void glTexImage1D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLint") int var4,
      @NativeType("GLenum") int var5,
      @NativeType("GLenum") int var6,
      @Nullable @NativeType("void const *") double[] var7
   ) {
      GL11C.glTexImage1D(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static void glTexImage2D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLsizei") int var4,
      @NativeType("GLint") int var5,
      @NativeType("GLenum") int var6,
      @NativeType("GLenum") int var7,
      @Nullable @NativeType("void const *") short[] var8
   ) {
      GL11C.glTexImage2D(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static void glTexImage2D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLsizei") int var4,
      @NativeType("GLint") int var5,
      @NativeType("GLenum") int var6,
      @NativeType("GLenum") int var7,
      @Nullable @NativeType("void const *") int[] var8
   ) {
      GL11C.glTexImage2D(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static void glTexImage2D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLsizei") int var4,
      @NativeType("GLint") int var5,
      @NativeType("GLenum") int var6,
      @NativeType("GLenum") int var7,
      @Nullable @NativeType("void const *") float[] var8
   ) {
      GL11C.glTexImage2D(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static void glTexImage2D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLsizei") int var4,
      @NativeType("GLint") int var5,
      @NativeType("GLenum") int var6,
      @NativeType("GLenum") int var7,
      @Nullable @NativeType("void const *") double[] var8
   ) {
      GL11C.glTexImage2D(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static void glTexParameteriv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLint const *") int[] var2) {
      GL11C.glTexParameteriv(var0, var1, var2);
   }

   public static void glTexParameterfv(@NativeType("GLenum") int var0, @NativeType("GLenum") int var1, @NativeType("GLfloat const *") float[] var2) {
      GL11C.glTexParameterfv(var0, var1, var2);
   }

   public static void glTexSubImage1D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLenum") int var4,
      @NativeType("GLenum") int var5,
      @NativeType("void const *") short[] var6
   ) {
      GL11C.glTexSubImage1D(var0, var1, var2, var3, var4, var5, var6);
   }

   public static void glTexSubImage1D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLenum") int var4,
      @NativeType("GLenum") int var5,
      @NativeType("void const *") int[] var6
   ) {
      GL11C.glTexSubImage1D(var0, var1, var2, var3, var4, var5, var6);
   }

   public static void glTexSubImage1D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLenum") int var4,
      @NativeType("GLenum") int var5,
      @NativeType("void const *") float[] var6
   ) {
      GL11C.glTexSubImage1D(var0, var1, var2, var3, var4, var5, var6);
   }

   public static void glTexSubImage1D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLsizei") int var3,
      @NativeType("GLenum") int var4,
      @NativeType("GLenum") int var5,
      @NativeType("void const *") double[] var6
   ) {
      GL11C.glTexSubImage1D(var0, var1, var2, var3, var4, var5, var6);
   }

   public static void glTexSubImage2D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLint") int var3,
      @NativeType("GLsizei") int var4,
      @NativeType("GLsizei") int var5,
      @NativeType("GLenum") int var6,
      @NativeType("GLenum") int var7,
      @NativeType("void const *") short[] var8
   ) {
      GL11C.glTexSubImage2D(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static void glTexSubImage2D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLint") int var3,
      @NativeType("GLsizei") int var4,
      @NativeType("GLsizei") int var5,
      @NativeType("GLenum") int var6,
      @NativeType("GLenum") int var7,
      @NativeType("void const *") int[] var8
   ) {
      GL11C.glTexSubImage2D(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static void glTexSubImage2D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLint") int var3,
      @NativeType("GLsizei") int var4,
      @NativeType("GLsizei") int var5,
      @NativeType("GLenum") int var6,
      @NativeType("GLenum") int var7,
      @NativeType("void const *") float[] var8
   ) {
      GL11C.glTexSubImage2D(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static void glTexSubImage2D(
      @NativeType("GLenum") int var0,
      @NativeType("GLint") int var1,
      @NativeType("GLint") int var2,
      @NativeType("GLint") int var3,
      @NativeType("GLsizei") int var4,
      @NativeType("GLsizei") int var5,
      @NativeType("GLenum") int var6,
      @NativeType("GLenum") int var7,
      @NativeType("void const *") double[] var8
   ) {
      GL11C.glTexSubImage2D(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static void glVertex2fv(@NativeType("GLfloat const *") float[] var0) {
      long var1 = GL.getICD().glVertex2fv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 2);
      }

      JNI.callPV(var0, var1);
   }

   public static void glVertex2sv(@NativeType("GLshort const *") short[] var0) {
      long var1 = GL.getICD().glVertex2sv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 2);
      }

      JNI.callPV(var0, var1);
   }

   public static void glVertex2iv(@NativeType("GLint const *") int[] var0) {
      long var1 = GL.getICD().glVertex2iv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 2);
      }

      JNI.callPV(var0, var1);
   }

   public static void glVertex2dv(@NativeType("GLdouble const *") double[] var0) {
      long var1 = GL.getICD().glVertex2dv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 2);
      }

      JNI.callPV(var0, var1);
   }

   public static void glVertex3fv(@NativeType("GLfloat const *") float[] var0) {
      long var1 = GL.getICD().glVertex3fv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 3);
      }

      JNI.callPV(var0, var1);
   }

   public static void glVertex3sv(@NativeType("GLshort const *") short[] var0) {
      long var1 = GL.getICD().glVertex3sv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 3);
      }

      JNI.callPV(var0, var1);
   }

   public static void glVertex3iv(@NativeType("GLint const *") int[] var0) {
      long var1 = GL.getICD().glVertex3iv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 3);
      }

      JNI.callPV(var0, var1);
   }

   public static void glVertex3dv(@NativeType("GLdouble const *") double[] var0) {
      long var1 = GL.getICD().glVertex3dv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 3);
      }

      JNI.callPV(var0, var1);
   }

   public static void glVertex4fv(@NativeType("GLfloat const *") float[] var0) {
      long var1 = GL.getICD().glVertex4fv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 4);
      }

      JNI.callPV(var0, var1);
   }

   public static void glVertex4sv(@NativeType("GLshort const *") short[] var0) {
      long var1 = GL.getICD().glVertex4sv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 4);
      }

      JNI.callPV(var0, var1);
   }

   public static void glVertex4iv(@NativeType("GLint const *") int[] var0) {
      long var1 = GL.getICD().glVertex4iv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 4);
      }

      JNI.callPV(var0, var1);
   }

   public static void glVertex4dv(@NativeType("GLdouble const *") double[] var0) {
      long var1 = GL.getICD().glVertex4dv;
      if (Checks.CHECKS) {
         Checks.check(var1);
         Checks.check(var0, 4);
      }

      JNI.callPV(var0, var1);
   }

   static {
      GL.initialize();
   }
}
