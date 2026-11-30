// sub_367bd0 at 0x367bd0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_367bd0()
{
    stack_10 = x30;
    stack_8 = x29;
    x1 += 0xe0;
    while (true) {
        if (x1 == 0) {
            goto label_367c0c;
        } else {
            x2 = *(void*)(x1 + 0xa0);
            if (x0 < x2 /* unsigned */) {
label_367be8:
                x1 = *(void*)(x1 + 0x248);
                continue;
            } else {
                x2 = *(void*)(x1 + 0xa8);
                if (x0 >= x2 /* unsigned */) {
                    goto label_367be8;
                } else {
                    goto label_367c08;
                }
                break;
            }
            break;
        }
        break;
    }
label_367c10:
    if (x1 == 0) {
        x0 = xzr;
        x1 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x2 = *(void*)(x1 + 0xb0);
        x3 = *(void*)(x1 + 0x150)[0]; x4 = *(void*)(x1 + 0x150)[1];
        x5 = x0 - x2;
        if (x4 <= 1) {
label_367c48:
            w3 = w5;
            x2 = x3 + x2;
            x3 = *(void*)(x1 + 0x98)[0]; x4 = *(void*)(x1 + 0x98)[1];
            x2 -= x4;
            __asm("lsr x4, x2, #0xc");
            x2 &= 0xfff;
            __asm("lsl x4, x4, #0x2");
            x4 += (x4 << 2);
            x3 = x4 + x3;
            w4 = *(void*)(x3);
            x3 += 4;
            x2 = x3 + ((uint64_t)x2 >> 8);
            w2 = *(void*)(x2);
            x2 += x4;
            while (true) {
                x3 = *(void*)(x1 + 0x80)[0]; x4 = *(void*)(x1 + 0x80)[1];
                x6 = x2 + 1;
                w7 = w6;
                if (x7 >= x4 /* unsigned */) {
                    goto label_367ce4;
                } else {
                    x7 = x3 + (x7 << 3);
                    w7 = *(void*)(x7);
                    if (w5 >= w7 /* unsigned */) {
                        x2 = x6;
                        continue;
                    } else {
                        break;
                    }
                }
            }
            if (x2 >= x4 /* unsigned */) {
label_367ce0:
                sub_36bea0();
label_367ce4:
                sub_36bea0();
label_367ce8:
                x3 = x7 + 0x18;
                x6 += 1;
label_367cf0:
                if (x6 >= x4) {
                    goto label_367c48;
                } else {
                    x7 = x3;
                    x8 = *(void*)(x3 + 16);
                    x3 = *(void*)(x3)[0]; x9 = *(void*)(x3)[1];
                    if (x0 < x8 /* unsigned */) {
                        x0 = xzr;
                        x1 = xzr;
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    } else {
                        x9 -= x3;
                        x9 = x8 + x9;
                        x10 = x4 - 1;
                        __asm("cinc x9, x9, eq");
                        if (x0 >= x9 /* unsigned */) {
                            goto label_367ce8;
                        } else {
                            x4 = x0 - x8;
                            x5 = x4 + x3;
                            goto label_367c48;
                        }
                    }
                }
            } else {
                x2 = x3 + (x2 << 3);
                w2 = *(void*)(x2 + 4);
                x3 = *(void*)(x1 + 0x68)[0]; x4 = *(void*)(x1 + 0x68)[1];
                if (x2 >= x4 /* unsigned */) {
                    sub_36bea0();
                    goto label_367ce0;
                } else {
                    x0 = x3 + x2;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                }
            }
        } else {
            x6 = xzr;
            goto label_367cf0;
        }
    }
label_367c08:
    goto label_367c10;
label_367c0c:
    x1 = xzr;
    goto label_367c10;
}

