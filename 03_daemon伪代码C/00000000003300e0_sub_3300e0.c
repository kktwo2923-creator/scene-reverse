// sub_3300e0 at 0x3300e0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3300e0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_80 = x30;
    stack_8 = x29;
    stack_88 = x0;
    x27 = *(void*)(x0);
    x0 += 0x20;
    x0 = sub_3306a0(x0, x1);
    x1 = x0 - 1;
    stack_2c = w1;
    x0 = stack_88;
    x2 = x0 + 16;
    stack_70 = x2;
    __asm("ubfx x3, x1, #0x9, #0x17");
    stack_30 = x3;
    x4 = *(void*)(x2);
    while (true) {
        if (x4 > x3 /* unsigned */) {
            goto label_330278;
        } else {
            sub_30b8d0();
            x1 = stack_70;
            x2 = *(void*)(x1);
            stack_40 = x2;
            x3 = stack_30;
            if (x2 > x3 /* unsigned */) {
                sub_30bda0(stack_88);
                x0 = stack_88;
                w1 = stack_2c;
                x2 = stack_70;
                x3 = stack_30;
                x4 = stack_40;
                continue;
            } else {
                goto label_330188;
            }
            break;
        }
        break;
    }
label_3302a0:
    x27 = *(void*)(x0);
    x1 &= 0x1ff;
    x0 += 0x200;
    x0 += (x1 << 3);
    x1 = stack_90;
    *(void*)(x0) = x1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_330188:
    x4 = stack_88;
    x5 = x4 + 8;
    x6 = *(void*)(x5);
    x7 = *(void*)(x4 + 0x18);
    if (x2 == x7) {
        x3 = x7 + x7;
        x4 = 0x100;
        __asm("csel x3, x4, x3, eq");
        stack_38 = x3;
        __asm("lsl x0, x3, #0x3");
        x2 += 0xba0;
        sub_30e2d0(x0, *(uint64_t*)0x698548, x2, x3, x4, x5, x6);
        x3 = stack_88;
        x4 = *(void*)(x3 + 0x18);
        if (x4 != 0) {
            __asm("lsl x2, x4, #0x3");
            sub_36c0b0(x0, stack_60);
            x0 = stack_50;
            x3 = stack_88;
        }
        x1 = stack_68;
        *(void*)(x1) = x0;
        x1 = stack_38;
        *(void*)(x3 + 0x18) = x1;
        x6 = x0;
    }
    x0 += 0x7e0;
    x0 = sub_330620(x0, x1, x2, x3, x4, x5, x6);
    stack_58 = x0;
    x1 = stack_40;
    x1 += 1;
    x2 = stack_48;
    x3 = stack_30;
    x2 += (x3 << 3);
    *(void*)(x2) = x0;
    x2 = stack_70;
    sub_30bda0(stack_88, x1);
    w1 = stack_2c;
    x0 = stack_58;
    goto label_3302a0;
label_330278:
    x2 = x0 + 8;
    x2 = *(void*)(x2);
    x2 += (x3 << 3);
    x0 = *(void*)(x2);
    goto label_3302a0;
}

