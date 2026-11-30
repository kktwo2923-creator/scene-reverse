// sub_34a510 at 0x34a510, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34a510()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_34a8f0:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_20 = w3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            w3 = stack_20;
            continue;
        }
    }
label_34a5f0:
    if (((w3 >> 0) & 1) == 0) {
        x0 = *(void*)(x6 + 0x50);
        if (x0 == 0) {
            w0 = *(uint64_t*)0x6e5aa0;
            if (w0 != 0) {
                x0 = sub_36bbd0(*(void*)(x6 + 0x48));
                *(void*)(x25)[0] = x2; *(void*)(x25)[1] = x0;
            }
            *(void*)(x6 + 0x48) = x2;
        } else {
            w1 = *(uint64_t*)0x6e5aa0;
            if (w1 != 0) {
                sub_36bbd0(x0, *(void*)(x0 + 0x48));
                *(void*)(x25)[0] = x2; *(void*)(x25)[1] = x1;
            }
            *(void*)(x0 + 0x48) = x2;
        }
        w0 = *(uint64_t*)0x6e5aa0;
        if (w0 != 0) {
            x0 = sub_36bbe0(*(void*)(x6 + 0x50), *(void*)(x2 + 0x48));
            *(void*)(x25) = x2;
            *(void*)(x25 + 8)[0] = x0; *(void*)(x25 + 8)[1] = x1;
        }
        *(void*)(x6 + 0x50) = x2;
        *(void*)(x2 + 0x48) = xzr;
        w0 = *(void*)(x6 + 0x3e);
        x1 = x0;
        x2 = 0xffff;
        if (w1 != w2) {
            x0 += 1;
            *(void*)(x6 + 0x3e) = w0;
        }
    } else {
        w0 = *(uint64_t*)0x6e6aa0;
        if (w0 != 0) {
            x0 = sub_36bbd0(*(void*)(x4));
            *(void*)(x25)[0] = x2; *(void*)(x25)[1] = x0;
        }
        *(void*)(x4) = x2;
        w0 = *(void*)(x6 + 0x38);
        *(void*)(x2 + 0x38) = w0;
        x0 = *(void*)(x6 + 0x28);
        *(void*)(x2 + 0x28) = x0;
        x0 = *(void*)(x6 + 0x40);
        w1 = *(uint64_t*)0x6e6aa0;
        if (w1 != 0) {
            x0 = sub_36bbd0(x0, *(void*)(x2 + 0x40));
            *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x1;
        }
        *(void*)(x2 + 0x40) = x0;
        x0 = *(void*)(x6 + 16);
        w1 = *(uint64_t*)0x6e6aa0;
        if (w1 != 0) {
            x0 = sub_36bbd0(x0, *(void*)(x2 + 16));
            *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x1;
        }
        *(void*)(x2 + 16) = x0;
        x1 = *(void*)(x6 + 8);
        w3 = *(uint64_t*)0x6e6aa0;
        if (w3 != 0) {
            sub_36bbd0(x0, x1, x2, *(void*)(x2 + 8));
            *(void*)(x25)[0] = x1; *(void*)(x25)[1] = x3;
        }
        *(void*)(x2 + 8) = x1;
        if (x0 != 0) {
            w1 = *(uint64_t*)0x6e5aa0;
            if (w1 != 0) {
                sub_36bbd0(x0, *(void*)(x0 + 0x40));
                *(void*)(x25)[0] = x2; *(void*)(x25)[1] = x1;
            }
            *(void*)(x0 + 0x40) = x2;
        }
        x0 = *(void*)(x2 + 8);
        if (x0 != 0) {
            w1 = *(uint64_t*)0x6e5aa0;
            if (w1 != 0) {
                sub_36bbd0(x0, *(void*)(x0 + 0x40));
                *(void*)(x25)[0] = x2; *(void*)(x25)[1] = x1;
            }
            *(void*)(x0 + 0x40) = x2;
        }
        w0 = *(uint64_t*)0x6e5aa0;
        if (w0 != 0) {
            x0 = sub_36bbd0(*(void*)(x2 + 0x48));
            *(void*)(x25)[0] = x6; *(void*)(x25)[1] = x0;
        }
        *(void*)(x2 + 0x48) = x6;
        x0 = *(void*)(x6 + 0x50);
        w1 = *(uint64_t*)0x6e5aa0;
        if (w1 != 0) {
            x0 = sub_36bbd0(x0, *(void*)(x2 + 0x50));
            *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x1;
        }
        *(void*)(x2 + 0x50) = x0;
        if (x0 == 0) {
            w0 = *(uint64_t*)0x6e5aa0;
            if (w0 != 0) {
                x0 = sub_36bbd0(*(void*)(x2 + 0x50));
                *(void*)(x25)[0] = x6; *(void*)(x25)[1] = x0;
            }
            *(void*)(x2 + 0x50) = x6;
        }
        w0 = *(void*)(x6 + 0x3e);
        *(void*)(x2 + 0x3e) = w0;
        x1 = x0;
        x3 = 0xffff;
        if (w1 != w3) {
            x0 += 1;
            *(void*)(x2 + 0x3e) = w0;
        }
        w0 = *(uint64_t*)0x6e5aa0;
        if (w0 != 0) {
            x1 = *(void*)(x6 + 8)[0]; x2 = *(void*)(x6 + 8)[1];
            x0 = sub_36bbf0(*(void*)(x6 + 0x40), x1, x2, *(void*)(x6 + 0x50));
            *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x2;
            *(void*)(x25 + 16)[0] = x1; *(void*)(x25 + 16)[1] = x3;
        }
        *(void*)(x6 + 0x40) = xzr;
        *(void*)(x6 + 8)[0] = xzr; *(void*)(x6 + 8)[1] = xzr;
        *(void*)(x6 + 0x50) = xzr;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    x27 = *(void*)(x2);
    stack_20 = x28;
    w4 = *(uint64_t*)0x6e6aa0;
    if (w4 != 0) {
        sub_36bbd0(x0, x1, x2, x3, *(void*)(x2));
        *(void*)(x25)[0] = x28; *(void*)(x25)[1] = x4;
    }
    x4 = stack_20;
    *(void*)(x2) = x4;
    w5 = *(uint64_t*)0x6e6aa0;
    if (w5 != 0) {
        sub_36bbd0(x0, x1, x2, x3, x4, *(void*)(x2 + 0x18));
        *(void*)(x25)[0] = x1; *(void*)(x25)[1] = x5;
    }
    *(void*)(x2 + 0x18) = x1;
    x5 = x1;
    *(void*)(x2 + 0x20) = x1;
    x27 = *(void*)(x4);
    w6 = *(uint64_t*)0x6e6aa0;
    if (w6 != 0) {
        x7 = *(void*)(x2 + 8)[0]; x8 = *(void*)(x2 + 8)[1];
        sub_36bbf0(x0, x1, x2, x3, x4, x5, *(void*)(x4 + 0x140));
        *(void*)(x25)[0] = x2; *(void*)(x25)[1] = x6;
        *(void*)(x25 + 16)[0] = x7; *(void*)(x25 + 16)[1] = x8;
    }
    *(void*)(x4 + 0x140) = x2;
    *(void*)(x2 + 8)[0] = xzr; *(void*)(x2 + 8)[1] = xzr;
    *(void*)(x2 + 0x3e) = wzr;
    x4 = x0 + 8;
    x6 = *(void*)(x0 + 8);
    x1 = xzr;
    while (true) {
        if (x6 == 0) {
            goto label_34a808;
        } else {
            x7 = x5;
            x8 = *(void*)(x6 + 0x20);
            if (x5 == x8) {
                break;
            } else {
                if (/* AboveEq */ flags) {
                    x4 = x6 + 8;
                } else {
                    x4 = x6 + 16;
                }
                x8 = *(void*)(x4);
                x5 = x7;
                x1 = x6;
                x6 = x8;
                continue;
            }
        }
    }
    goto label_34a5f0;
label_34a808:
    x3 = *(void*)(x28 + 0x30);
    x5 = *(void*)(x3 + 0x668);
    x6 = 0x5f89e29b87429bd1;
    x5 -= x6;
    x6 = -0x18fc812e5f4bd725;
    x6 ^= x5;
    __asm("umulh x7, x5, x6");
    x6 = x5 * x6;
    x6 ^= x7;
    x6 |= 1;
    *(void*)(x3 + 0x668) = x5;
    *(void*)(x2 + 0x38) = w6;
    w3 = *(uint64_t*)0x6e5aa0;
    if (w3 != 0) {
        sub_36bbf0(x0, x1, x2, *(void*)(x2 + 0x40), x4, *(void*)(x4));
        *(void*)(x25)[0] = x1; *(void*)(x25)[1] = x3;
        *(void*)(x25 + 16)[0] = x2; *(void*)(x25 + 16)[1] = x5;
    }
    stack_38 = x0;
    stack_48 = x2;
    *(void*)(x2 + 0x40) = x1;
    *(void*)(x4) = x2;
    while (true) {
        x1 = *(void*)(x2 + 0x40);
        if (x1 == 0) {
            break;
        } else {
            w3 = *(void*)(x1 + 0x38);
            w4 = *(void*)(x2 + 0x38);
            if (w4 >= w3 /* unsigned */) {
                break;
            } else {
                x3 = *(void*)(x1 + 16);
                if (x2 == x3) {
                    sub_34adf0();
label_34a884:
                    x0 = stack_38;
                    x2 = stack_48;
                    continue;
                } else {
                    x3 = *(void*)(x1 + 8);
                    if (x2 != x3) {
                        goto label_34a8d8;
                    } else {
                        sub_34aca0();
                        goto label_34a884;
                    }
                }
            }
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_34a8d8:
    x0 += 0x60;
    x1 += 0x4f0;
    sub_364d90();
    goto label_34a8f0;
}

