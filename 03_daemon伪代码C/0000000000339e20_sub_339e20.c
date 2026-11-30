// sub_339e20 at 0x339e20, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_339e20()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_33a0ec:
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, w1, x2, x30, x4);
            x0 = stack_8;
            w1 = stack_10;
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28;
            continue;
        }
    }
label_339fcc:
    x0 = stack_78;
    if (x0 == 0) {
        sub_36c7b0();
        x0 = stack_8;
    }
    stack_38 = x0;
    w2 = stack_23;
    x3 = stack_40;
    x1 = x0 - x3;
    if (w2 == 1) {
label_33a000:
        x0 += 0x628;
        sub_3098d0();
    } else {
        if (w2 != 2) {
            x0 += 0xb38;
            sub_3098d0();
        } else {
            goto label_33a000;
        }
    }
    w2 = *(uint64_t*)0x6be530;
    if (((w2 >> 0) & 1) != 0) {
        sub_3596d0();
    } else {
        x1 = xzr;
        x0 = xzr;
    }
    if (x1 != 0) {
        sub_359c80(x0);
        x2 = stack_48;
        w3 = *(void*)(x2 + 0x350);
        if (w3 == 0) {
            x0 = x2 + 0x320;
            *(void*)(x0) = wzr;
        } else {
            x0 = x3 - 1;
            *(void*)(x2 + 0x350) = w0;
        }
        x0 = *(void*)(x2 + 0x108);
        x1 = x0 - 1;
        *(void*)(x2 + 0x108) = w1;
        if (w0 == 1) {
            w0 = *(void*)(x28 + 0xb1);
            if (((w0 >> 0) & 1) != 0) {
                x0 = -0x522;
                *(void*)(x28 + 16) = x0;
            }
        }
    }
    sub_3652d0();
    x0 = stack_50;
    x1 = *(void*)(x0 + 0x108);
    x2 = x1 - 1;
    *(void*)(x0 + 0x108) = w2;
    if (w1 == 1) {
        w1 = *(void*)(x28 + 0xb1);
        if (((w1 >> 0) & 1) != 0) {
            x1 = -0x522;
            *(void*)(x28 + 16) = x1;
        }
    }
    x0 = stack_38;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_70 = x30;
    stack_8 = x29;
    stack_78 = x0;
    stack_40 = x2;
    stack_23 = w1;
    x3 = *(void*)(x28 + 0x30);
    x4 = *(void*)(x3 + 0x108);
    x4 += 1;
    *(void*)(x3 + 0x108) = w4;
    x3 = *(void*)(x28 + 0x30);
    stack_50 = x3;
    x4 += 0x610;
    w4 = *(uint64_t*)0x6e5610;
    if (w4 != 0) {
        x0 = sub_331e30(xzr);
        stack_28 = x0;
        sub_33e830(sp + 0x28, w1, w2);
        x0 = stack_24;
        if (w0 != 0) {
            w1 = *(uint64_t*)0x6e55b0;
            if (((w1 >> 0) & 1) == 0) {
                x1 += 0x668;
                while (true) {
                    __asm("ldaxr w2, [x1]");
                    x2 += x0;
                    __asm("stlxr w27, w2, [x1]");
                    if (x27 == 0) break;
                }
            } else {
                x1 += 0x668;
                __asm("ldaddal w0, w2, [x1]");
                x2 += x0;
            }
        }
    }
    x0 += 0x5a0;
    sub_30b8d0();
    x1 = *(uint64_t*)0x6e5630;
    x2 = *(uint64_t*)0x6e5638;
    if (w2 == 0) {
        x2 = x1;
    } else {
        *(uint64_t*)0x6e5638 = wzr;
    }
    x0 = sub_342710(x2);
    stack_58 = x0;
    x1 += 0x688;
    *(uint64_t*)0x6bd688 = wzr;
    x1 += 0x698;
    w2 = *(uint64_t*)0x6bd698;
    __asm("ubfx x2, x2, #0x0, #0x8");
    if (w2 != 0) {
        *(void*)(x1) = wzr;
        x0 += 0x6a0;
        sub_30b390();
    }
    x0 += 0x5a0;
    sub_30bda0();
    x0 = stack_58;
    while (true) {
        if (x0 == 0) {
            break;
        } else {
            x3 = *(void*)(x0 + 8);
            stack_60 = x3;
            x4 = *(void*)(x0 + 0x30);
            if (x4 == 0) {
                sub_33b840(xzr, x0, -1);
label_339f78:
                x0 = stack_60;
                continue;
            } else {
                *(void*)(x0 + 0x30) = xzr;
                x2 = *(void*)(x4 + 0xd8);
                if (x2 != 0) {
                    goto label_33a0d8;
                } else {
                    x1 = x4 + 0x158;
                    *(void*)(x4 + 0xd8) = x0;
                    sub_30b390(x1);
                    goto label_339f78;
                }
            }
        }
        break;
    }
    goto label_339fcc;
label_33a0d8:
    sub_365130("", 0x25);
    goto label_33a0ec;
}

