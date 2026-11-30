// sub_31ff30 at 0x31ff30, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31ff30()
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
    stack_50 = x30;
    stack_8 = x29;
    stack_58 = x0;
    x1 = x0 + 0x68;
    x2 = x0 + 0x70;
    x3 = x0 + 0xa0;
    x4 = x0 + 0xa8;
    x5 = x0 + 0xb0;
    x6 = x0 + 0x80;
    stack_40 = x6;
    x6 = x0 + 0x90;
    stack_38 = x6;
    x6 = x0 + 0x88;
    stack_30 = x6;
    w6 = *(void*)(x0);
    x1 = *(void*)(x1);
    stack_20 = x1;
    x1 = *(void*)(x2);
    stack_18 = x1;
    x1 = *(void*)(x3);
    x2 = *(void*)(x4);
    x1 += x2;
    x2 = *(void*)(x5);
    x1 += x2;
    sub_320db0(x0, x1, x2, x3, x4, x5, w6);
    x1 = stack_40;
    x1 = *(void*)(x1);
    x2 = stack_38;
    x3 = *(void*)(x2);
    x4 = stack_58;
    x5 = *(void*)(x4 + 0x78);
    x1 = x5 + x1;
    x1 = x3 + x1;
    x3 = stack_30;
    x3 = *(void*)(x3);
    x5 = stack_18;
    x3 += x5;
    x2 = *(void*)(x2);
    x2 += x3;
    w3 = stack_14;
    x5 = 0x186a0;
    __asm("csel x3, x5, x3, lt");
    x5 = stack_28;
    if (x1 >= x5) {
        x3 = x1;
        x1 = x2;
        x2 = x3;
    } else {
        x6 = *(void*)(x4 + 0x58);
        x7 = x0 - x6;
        __asm("scvtf d0, x7");
        __asm("scvtf d1, x1");
        __asm("fdiv d0, d0, d1");
        __asm("scvtf d1, x2");
        __asm("fmul d0, d1, d0");
        __asm("fcvtzs x7, d0");
        x6 += x7;
        __asm("scvtf d0, w3");
        0 = *(uint64_t*)0xf12c8;
        __asm("fdiv d0, d0, d1");
        __asm("fmov d1, #1.0");
        __asm("fadd d0, d1, d0");
        __asm("scvtf d1, x0");
        __asm("fmul d0, d1, d0");
        __asm("fcvtzs x3, d0");
        __asm("csel x0, x3, x6, lt");
        x1 = x2;
    }
    x3 = stack_20;
    if (x3 <= x0) {
        x1 = x2;
    } else {
        __asm("scvtf d0, x0");
        0 = *(uint64_t*)0xf10f0;
        __asm("fmul d0, d1, d0");
        __asm("fcvtzs x0, d0");
    }
    x1 -= x5;
    x0 -= x3;
    x2 = x4 + 0xf8;
    x3 = x4 + 0x100;
    x4 = 0x3e8;
    __asm("csel x1, x4, x1, lt");
    __asm("scvtf d0, x1");
    x1 = 1;
    __asm("csel x0, x1, x0, le");
    __asm("scvtf d1, x0");
    __asm("fdiv d2, d0, d1");
    __asm("fdiv d0, d1, d0");
    __asm("fmov x0, d2");
    *(void*)(x2) = x0;
    __asm("fmov x0, d0");
    *(void*)(x3) = x0;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

