// sub_333070 at 0x333070, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_333070()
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
    }
    stack_60 = x30;
    stack_8 = x29;
    sub_367bd0(x0, x1);
    x2 = stack_68;
    x0 = sub_352a30(x0, x1, 4, x2 - 1);
    __asm("sxtw x0, w0");
    x0 = sub_2f1da0();
    stack_2f = w0;
    stack_38 = x4;
    stack_30 = x5;
    stack_2e = w1;
    stack_2d = w2;
    stack_2c = w3;
    __asm("ubfx x6, x0, #0x0, #0x8");
    if (w6 != 0) {
        sub_332f40(stack_68, "", 0x19);
label_3330e0:
        w0 = stack_2d;
        if (((w0 >> 0) & 1) == 0) {
label_333160:
            x2 = stack_70;
            x4 = stack_38;
label_333100:
            w0 = stack_2c;
            if (((w0 >> 0) & 1) == 0) {
label_333154:
                x5 = stack_30;
label_33311c:
                stack_40[0] = x4; stack_40[1] = x5;
                w2 = stack_2e;
                stack_50 = w2;
                w2 = stack_2f;
                x0 += 0x8c0;
                x0 = sub_30a550(x0, sp + 0x40, w2);
                x0 += 0x8c0;
                sub_364d90(x0, x0);
label_333150:
                sub_36bea0();
                goto label_333154;
            } else {
                x27 = *(void*)(x2);
                x3 = stack_30;
                if (x3 >= 16 /* unsigned */) {
                    goto label_333150;
                } else {
                    x5 = *(void*)(x2 + (x3 << 3));
                    goto label_33311c;
                }
            }
        } else {
            x2 = stack_70;
            x27 = *(void*)(x2);
            x3 = stack_38;
            if (x3 >= 16 /* unsigned */) {
                sub_36bea0();
                goto label_333160;
            } else {
                x4 = *(void*)(x2 + (x3 << 3));
                goto label_333100;
            }
        }
    } else {
        sub_332f40(stack_68, " %wprogram type %s: %wduplicate symbol %s/sys/kernel/tracingcreate epoll fd: %wadd fd to epoll: %vinvalid zero offsetbad...", 0x12);
        goto label_3330e0;
    }
}

