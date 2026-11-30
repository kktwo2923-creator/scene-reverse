// sub_30bda0 at 0x30bda0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30bda0()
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
    stack_40 = x30;
    stack_8 = x29;
    stack_30 = x28;
    x3 += 0x7d0;
    x3 = *(uint64_t*)0x6e57d0;
    if (x3 > 0) {
        w4 = w3;
        x5 = *(void*)(x28 + 0x30);
        x6 = *(void*)(x5 + 0x668);
        x7 = 0x5f89e29b87429bd1;
        x6 -= x7;
        x7 = -0x18fc812e5f4bd725;
        x7 ^= x6;
        __asm("umulh x8, x6, x7");
        x7 = x6 * x7;
        x7 ^= x8;
        *(void*)(x5 + 0x668) = x6;
        x4 = -1;
        __asm("csel x3, x4, x3, ne");
        __asm("umull x3, w7, w3");
        __asm("lsr x3, x3, #0x20");
        __asm("cset x3, eq");
    } else {
        x3 = xzr;
    }
    if (((w3 >> 0) & 1) == 0) {
        x27 = *(void*)(x0);
        w3 = *(uint64_t*)0x6e55b0;
        if (((w3 >> 0) & 1) == 0) {
            while (true) {
                __asm("ldaxrb w3, [x0]");
                __asm("stlxrb w27, wzr, [x0]");
                if (x27 == 0) break;
            }
        } else {
            __asm("swpalb wzr, w3, [x0]");
        }
        x1 = xzr;
        x2 = xzr;
    } else {
        stack_48 = x0;
        x3 = *(void*)(x0);
        x1 = xzr;
label_30bf20:
        if ((x3 & -0x400) == 0) {
label_30bf9c:
            w3 = *(uint64_t*)0x6e55b0;
            if (((w3 >> 0) & 1) == 0) {
                while (true) {
                    __asm("ldaxrb w3, [x0]");
                    __asm("stlxrb w27, wzr, [x0]");
                    if (x27 == 0) break;
                }
            } else {
                __asm("swpalb wzr, w3, [x0]");
            }
            x1 = xzr;
            x2 = xzr;
        } else {
            if (((w3 >> 9) & 1) != 0) {
                goto label_30bf9c;
            } else {
                if (x1 == 0) {
                    sub_36c7b0(x0, x1, x2, x3);
                    x1 = stack_8;
                    x0 = stack_48;
                    x3 = stack_28;
                }
                x4 = x3 | 0x200;
                x4 &= -4;
                w5 = *(uint64_t*)0x6e55b0;
                if (((w5 >> 0) & 1) == 0) {
                    while (true) {
                        __asm("ldaxr x27, [x0]");
                        if (x27 != x3) {
                            break;
                        } else {
                            __asm("stlxr w27, x4, [x0]");
                            if (x27 == 0) break;
                            continue;
                        }
                        break;
                    }
                    __asm("cset x5, eq");
                } else {
                    x27 = x3;
                    __asm("casal x27, x4, [x0]");
                    __asm("cset x5, eq");
                }
                if (((w5 >> 0) & 1) == 0) {
label_30bf1c:
                    x3 = *(void*)(x0);
                    goto label_30bf20;
                } else {
                    x3 |= 2;
                    x2 = 1;
                }
            }
        }
    }
    if (((w3 >> 0) & 1) == 0) {
label_30bf0c:
        sub_365130("", 0x17);
        goto label_30bf1c;
    }
    if (((w3 >> 1) & 1) != 0) {
        x3 = x1;
        sub_30bfe0(x0, x2, x3);
    }
    x2 = stack_30;
    x3 = *(void*)(x2 + 0x30);
    x27 = *(void*)(x3);
    x4 = *(void*)(x28 + 0x30);
    x5 = *(void*)(x4 + 0x108);
    if (w5 == 1) {
        w4 = *(void*)(x4 + 0x2d8);
        if (((w4 >> 0) & 1) != 0) {
            sub_32ee80(x3 + 0x2a8);
            x2 = stack_30;
        }
    }
    x3 = *(void*)(x2 + 0x30);
    x4 = *(void*)(x3 + 0x108);
    x4 -= 1;
    *(void*)(x3 + 0x108) = w4;
    x3 = *(void*)(x2 + 0x30);
    x3 = *(void*)(x3 + 0x108);
    if (((w3 >> 31) & 1) != 0) {
        sub_365130("", 0x1b);
        goto label_30bf0c;
    }
    if (w3 == 0) {
        w0 = *(void*)(x2 + 0xb1);
        if (((w0 >> 0) & 1) != 0) {
            x0 = -0x522;
            *(void*)(x2 + 16) = x0;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

