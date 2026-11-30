// sub_362fc0 at 0x362fc0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_362fc0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_363108:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, w2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            w2 = stack_18;
            continue;
        }
    }
label_363040:
    if (x0 > 0x200 /* unsigned */) {
        sub_30d790();
    } else {
        sub_30d450();
    }
label_36307c:
    w3 = *(uint64_t*)0x6e6604;
    if (w3 != 0) {
        if (x1 != 0) {
            x3 = *(void*)(x28 + 0x30);
            x3 = *(void*)(x3 + 0xb8);
            if (x3 != 0) {
                x4 = *(void*)(x3 + 0x1b8);
                x5 = stack_38;
                x4 += x5;
                x4 -= x1;
                *(void*)(x3 + 0x1b8) = x4;
            }
        }
    }
    w3 = *(uint64_t*)0x6e710c;
    if (((w3 >> 0) & 1) != 0) {
        sub_30de40(x0, x1, stack_40);
        x0 = stack_20;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    if (x0 == 0) {
        x0 += 0x580;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_38 = x0;
        stack_40 = x1;
        stack_48 = w2;
        w3 = *(uint64_t*)0x6e610c;
        if (((w3 >> 0) & 1) == 0) {
label_363008:
            w3 = *(uint64_t*)0x6e6604;
            if (w3 != 0) {
                sub_30df90();
                x0 = stack_38;
                x1 = stack_40;
                w2 = stack_48;
            }
            x3 = 0x7ff8;
            if (x0 > x3 /* unsigned */) {
                sub_30daf0();
                goto label_36307c;
            } else {
                if (x1 == 0) {
label_363058:
                    if (x0 >= 16 /* unsigned */) {
label_363070:
                        sub_30d150();
                    } else {
                        x3 = *(void*)(x28 + 0xe4);
                        if (w3 != 0) {
                            goto label_363070;
                        } else {
                            sub_30ce50();
                        }
                    }
                    goto label_36307c;
                } else {
                    x3 = *(void*)(x1 + 8);
                    if (x3 == 0) {
                        goto label_363058;
                    } else {
                        if (((w2 >> 0) & 1) == 0) {
                            sub_365130("", 0x24);
                            goto label_363108;
                        } else {
                            goto label_363040;
                        }
                    }
                }
            }
        } else {
            x0 = sub_30dd60();
            if (x0 != 0) {
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                x0 = stack_38;
                x1 = stack_40;
                w2 = stack_48;
                goto label_363008;
            }
        }
    }
}

