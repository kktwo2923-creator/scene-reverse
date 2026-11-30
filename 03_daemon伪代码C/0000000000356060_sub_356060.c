// sub_356060 at 0x356060, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_356060()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_70 = x30;
    stack_8 = x29;
    stack_78 = x0;
    x4 += 0x440;
    x1 = xzr;
    while (true) {
        if (x1 < 4) {
            stack_38 = x1;
            stack_60 = x4;
            x2 = *(void*)(x4)[0]; x3 = *(void*)(x4)[1];
            x4 = x0 & 1;
            x5 += 0x3b0;
            x5 += (x4 << 5);
            stack_58 = x5;
            x5 = x1 + 1;
            stack_40 = x5;
            x4 = 0x140;
            __asm("csel x4, x4, xzr, ne");
            x5 += 0xe80;
            x4 = x5 + x4;
            x0 = sub_35c2a0(x4, x0);
            x4 = stack_38;
            x5 = stack_58;
            *(void*)(x5 + (x4 << 3)) = x0;
            x4 = stack_60;
            x4 += 16;
            x0 = stack_78;
            x1 = stack_40;
            continue;
        } else {
            break;
        }
        break;
    }
    x4 += 0x460;
    x1 = xzr;
    while (true) {
        if (x1 < 0x11) {
            stack_30 = x1;
            stack_60 = x4;
            x2 = *(void*)(x4)[0]; x3 = *(void*)(x4)[1];
            x4 = x0 & 1;
            x5 = x1 + 1;
            stack_40 = x5;
            x4 = 0x88;
            __asm("csel x4, x4, xzr, ne");
            x5 = 0x140;
            __asm("csel x5, x5, xzr, ne");
            x6 += 0x420;
            x4 = x6 + x4;
            stack_50 = x4;
            x4 += 0xe80;
            x4 += x5;
            x0 = sub_35c2a0(x4, x0);
            x4 = stack_30;
            x5 = stack_50;
            *(void*)(x5 + (x4 << 3)) = x0;
            x4 = stack_60;
            x4 += 16;
            x0 = stack_78;
            x1 = stack_40;
            continue;
        } else {
            break;
        }
        break;
    }
    x4 += 0xf80;
    x1 = xzr;
    while (true) {
        if (x1 < 3) {
            stack_28 = x1;
            stack_60 = x4;
            x2 = *(void*)(x4)[0]; x3 = *(void*)(x4)[1];
            x4 = x0 & 1;
            x5 = x1 + 1;
            stack_40 = x5;
            x4 = 0x18;
            __asm("csel x4, x4, xzr, ne");
            x5 = 0x140;
            __asm("csel x5, x5, xzr, ne");
            x6 += 0x3f0;
            x4 = x6 + x4;
            stack_48 = x4;
            x4 += 0xe80;
            x4 += x5;
            x0 = sub_35c2a0(x4, x0);
            x4 = stack_28;
            x5 = stack_48;
            *(void*)(x5 + (x4 << 3)) = x0;
            x4 = stack_60;
            x4 += 16;
            x0 = stack_78;
            x1 = stack_40;
            continue;
        } else {
            break;
        }
        break;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

