// sub_341630 at 0x341630, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_341630()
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
    stack_30 = x30;
    stack_8 = x29;
    stack_38 = x0;
    while (true) {
        x1 = *(void*)(x0 + 0x9a0);
        if (x1 != 0) {
            break;
        } else {
            x2 = *(uint64_t*)0x6be640;
            if (x2 != 0) {
label_341688:
                x0 += 0x638;
                sub_30b8d0();
                x1 = stack_38;
                while (true) {
                    x2 = *(void*)(x1 + 0x9a8);
                    if (w2 >= 0x20) {
                        break;
                    } else {
                        x2 = *(uint64_t*)0x6bd640;
                        if (x2 != 0) {
                            x3 = *(void*)(x2 + 0xa0);
                            *(uint64_t*)0x6bd640 = x3;
                            x3 = *(uint64_t*)0x6bd648;
                            x3 -= 1;
                            *(uint64_t*)0x6bd648 = w3;
                        }
                        if (x2 != 0) {
label_3416a0:
                            x3 = *(void*)(x1 + 0x9a0);
                            *(void*)(x2 + 0xa0) = x3;
                            *(void*)(x1 + 0x9a0) = x2;
                            x2 = *(void*)(x1 + 0x9a8);
                            x2 += 1;
                            *(void*)(x1 + 0x9a8) = w2;
                            continue;
                        } else {
                            x2 = *(uint64_t*)0x6bd650;
                            if (x2 != 0) {
                                x3 = *(void*)(x2 + 0xa0);
                                *(uint64_t*)0x6bd650 = x3;
                                x3 = *(uint64_t*)0x6bd658;
                                x3 -= 1;
                                *(uint64_t*)0x6bd658 = w3;
                            }
                            if (x2 != 0) {
                                goto label_3416a0;
                            } else {
                                goto label_341734;
                            }
                            break;
                        }
                        break;
                    }
                    break;
                }
label_341650:
                x0 += 0x638;
                sub_30bda0();
                x0 = stack_38;
                continue;
            } else {
                x2 = *(uint64_t*)0x6be650;
                if (x2 == 0) {
                    break;
                } else {
                    goto label_341688;
                }
                break;
            }
            break;
        }
        break;
    }
    if (x1 != 0) {
        x2 = *(void*)(x1 + 0xa0);
        *(void*)(x0 + 0x9a0) = x2;
        x2 = *(void*)(x0 + 0x9a8);
        x2 -= 1;
        *(void*)(x0 + 0x9a8) = w2;
    }
    if (x1 == 0) {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_10 = x1;
        x2 = *(void*)(x1);
        if (x2 != 0) {
            x3 = *(void*)(x1 + 8);
            x2 = x3 - x2;
            w3 = *(uint64_t*)0x697388;
            if (x3 != x2) {
                x0 = &sub_341860;
                stack_18[0] = x0; stack_18[1] = x1;
                x0 = sp + 0x18;
                sub_3699f0(x0);
                x1 = stack_10;
            }
        }
        x2 = *(void*)(x1);
        if (x2 == 0) {
            x0 = &sub_341810;
            stack_18[0] = x0; stack_18[1] = x1;
            x0 = sp + 0x18;
            sub_3699f0(x0);
            x0 = stack_10;
            x1 = *(void*)(x0);
            x1 += 0x3a0;
            *(void*)(x0 + 16) = x1;
            x1 = x0;
        }
        x0 = x1;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
label_341734:
    goto label_341650;
}

