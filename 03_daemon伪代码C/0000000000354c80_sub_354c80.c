// sub_354c80 at 0x354c80, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_354c80()
{
    while (true) {
        x16 = *(void*)(x28 + 0x18);
        if (sp <= x16 /* unsigned */) {
label_354de4:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_36d420(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
label_354d34:
    x0 = x4;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    stack_48 = x0;
    stack_50 = x1;
    stack_58 = x2;
    x27 = *(void*)(x0);
    while (true) {
        x3 = *(void*)(x0 + 8)[0]; x4 = *(void*)(x0 + 8)[1];
        if (x4 == 0) {
            goto label_354dac;
        } else {
            x3 = *(void*)(x3)[0]; x4 = *(void*)(x3)[1];
            x5 = *(void*)(x3 + 0x48);
            if (x0 != x5) {
                goto label_354dd0;
            } else {
                x5 = x3 + 8;
                stack_30 = x5;
                w6 = *(void*)(x5);
                if ((w6 & 6) != 0) {
label_354d0c:
                    stack_28 = x3;
                    sub_30b8d0(x3);
                    x0 = sub_353550(stack_28);
                    if (((w0 >> 0) & 1) != 0) {
                        x0 = stack_28;
                        w1 = *(void*)(x0 + 9);
                        x2 = stack_30;
                        sub_30bda0(x0, w1);
                        x0 = stack_48;
                        x1 = stack_50;
                        x2 = stack_58;
                        continue;
                    } else {
                        break;
                    }
                } else {
                    if (x1 < x4) {
                        goto label_354d34;
                    } else {
                        goto label_354d0c;
                    }
                }
            }
        }
    }
    x0 = stack_28;
    w3 = *(void*)(x0 + 9);
    if (((w3 >> 0) & 1) == 0) {
label_354dbc:
        sub_365130("", 0x15);
label_354dd0:
        sub_365130("bad tshangupkillederrno %w: %s\n    \tuint16uint32uint64chan<-<-chan ValuevendorUNSPECVENDORpublicDirect空闲actionfexit+lsm....", 6);
        goto label_354de4;
    } else {
        if (((w3 >> 1) & 1) != 0) {
            goto label_354dbc;
        } else {
            x4 = *(void*)(x0 + 0x18);
            x1 = stack_50;
            if (x1 >= x4) {
                sub_354e00(x0, x1, stack_58);
                x0 = xzr;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                x1 = stack_30;
                sub_30bda0(x0, x1, x2, w3);
                x1 = stack_28;
                x0 = *(void*)(x1 + 0x18);
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        }
    }
label_354dac:
    x0 = -1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

