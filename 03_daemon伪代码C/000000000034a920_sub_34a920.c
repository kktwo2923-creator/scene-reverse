// sub_34a920 at 0x34a920, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34a920()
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
    stack_40 = x30;
    stack_8 = x29;
    x3 = x0 + 8;
    x4 = *(void*)(x0 + 8);
    while (true) {
        if (x4 == 0) {
            goto label_34ab18;
        } else {
            x5 = x1;
            x6 = *(void*)(x4 + 0x20);
            if (x1 == x6) {
                break;
            } else {
                if (/* AboveEq */ flags) {
                    x3 = x4 + 8;
                } else {
                    x3 = x4 + 16;
                }
                x4 = *(void*)(x3);
                x1 = x5;
                continue;
            }
        }
    }
    stack_48 = x0;
    stack_28 = x4;
    x5 = *(void*)(x4 + 0x28);
    if (x5 != 0) {
        sub_36c7b0(x0, x1, x2, x3);
        x0 = stack_8;
        x3 = stack_30;
        x4 = stack_28;
        x1 = x0;
        x0 = stack_48;
    } else {
        x1 = xzr;
    }
    x5 = *(void*)(x4 + 0x48);
    if (x5 != 0) {
        w6 = *(uint64_t*)0x6e5aa0;
        if (w6 != 0) {
            sub_36bbd0(x0, x1, x2, x3, x4, x5, *(void*)(x3));
            *(void*)(x25)[0] = x5; *(void*)(x25)[1] = x6;
        }
        *(void*)(x3) = x5;
        w3 = *(void*)(x4 + 0x38);
        *(void*)(x5 + 0x38) = w3;
        x3 = *(void*)(x4 + 0x40);
        w6 = *(uint64_t*)0x6e5aa0;
        if (w6 != 0) {
            sub_36bbd0(x0, x1, x2, x3, x4, x5, *(void*)(x5 + 0x40));
            *(void*)(x25)[0] = x3; *(void*)(x25)[1] = x6;
        }
        *(void*)(x5 + 0x40) = x3;
        x3 = *(void*)(x4 + 16);
        w6 = *(uint64_t*)0x6e5aa0;
        if (w6 != 0) {
            sub_36bbd0(x0, x1, x2, x3, x4, x5, *(void*)(x5 + 16));
            *(void*)(x25)[0] = x3; *(void*)(x25)[1] = x6;
        }
        *(void*)(x5 + 16) = x3;
        if (x3 != 0) {
            w6 = *(uint64_t*)0x6e5aa0;
            if (w6 != 0) {
                sub_36bbd0(x0, x1, x2, x3, x4, x5, *(void*)(x3 + 0x40));
                *(void*)(x25)[0] = x5; *(void*)(x25)[1] = x6;
            }
            *(void*)(x3 + 0x40) = x5;
        }
        x3 = *(void*)(x4 + 8);
        w6 = *(uint64_t*)0x6e5aa0;
        if (w6 != 0) {
            sub_36bbd0(x0, x1, x2, x3, x4, x5, *(void*)(x5 + 8));
            *(void*)(x25)[0] = x3; *(void*)(x25)[1] = x6;
        }
        *(void*)(x5 + 8) = x3;
        if (x3 != 0) {
            w6 = *(uint64_t*)0x6e5aa0;
            if (w6 != 0) {
                sub_36bbd0(x0, x1, x2, x3, x4, x5, *(void*)(x3 + 0x40));
                *(void*)(x25)[0] = x5; *(void*)(x25)[1] = x6;
            }
            *(void*)(x3 + 0x40) = x5;
        }
        x3 = *(void*)(x5 + 0x48);
        if (x3 == 0) {
            w3 = *(uint64_t*)0x6e5aa0;
            if (w3 != 0) {
                sub_36bbc0(x0, x1, x2, *(void*)(x5 + 0x50));
                *(void*)(x25) = x3;
            }
            *(void*)(x5 + 0x50) = xzr;
        } else {
            x3 = *(void*)(x4 + 0x50);
            w6 = *(uint64_t*)0x6e5aa0;
            if (w6 != 0) {
                sub_36bbd0(x0, x1, x2, x3, x4, x5, *(void*)(x5 + 0x50));
                *(void*)(x25)[0] = x3; *(void*)(x25)[1] = x6;
            }
            *(void*)(x5 + 0x50) = x3;
        }
        w3 = *(void*)(x4 + 0x3e);
        *(void*)(x5 + 0x3e) = w3;
        x6 = x3;
        if (w6 > 1 /* unsigned */) {
            x3 -= 1;
            *(void*)(x5 + 0x3e) = w3;
        }
        *(void*)(x5 + 0x28) = x1;
        x3 = *(void*)(x4 + 0x50);
        x5 = *(void*)(x3 + 0x28);
        *(void*)(x3 + 0x28) = x1;
        w3 = *(uint64_t*)0x6e5aa0;
        if (w3 != 0) {
            x3 = *(void*)(x4 + 0x48)[0]; x6 = *(void*)(x4 + 0x48)[1];
            sub_36bbd0();
            *(void*)(x25)[0] = x3; *(void*)(x25)[1] = x6;
        }
        *(void*)(x4 + 0x48)[0] = xzr; *(void*)(x4 + 0x48)[1] = xzr;
    } else {
        stack_20 = x1;
        while (true) {
            x3 = *(void*)(x4 + 8);
            if (x3 != 0) {
label_34abd8:
                x2 = *(void*)(x4 + 16);
                if (x2 == 0) {
label_34abf0:
                    sub_34aca0(x0, x4);
                } else {
                    w2 = *(void*)(x2 + 0x38);
                    w3 = *(void*)(x3 + 0x38);
                    if (w3 > w2 /* unsigned */) {
label_34abfc:
                        sub_34adf0(x0, x4);
                    } else {
                        goto label_34abf0;
                    }
                }
label_34abb8:
                x0 = stack_48;
                x1 = stack_20;
                x4 = stack_28;
                continue;
            }
        }
label_34ac08:
        x3 = *(void*)(x4 + 0x40);
        if (x3 == 0) {
            w3 = *(uint64_t*)0x6e5aa0;
            if (w3 != 0) {
                sub_36bbc0(x0, x1, x2, *(void*)(x0 + 8));
                *(void*)(x25) = x3;
            }
            *(void*)(x0 + 8) = xzr;
        } else {
            x5 = *(void*)(x3 + 16);
            if (x4 != x5) {
                w5 = *(uint64_t*)0x6e5aa0;
                if (w5 != 0) {
                    sub_36bbc0(x0, x1, x2, x3, x4, *(void*)(x3 + 8));
                    *(void*)(x25) = x5;
                }
                *(void*)(x3 + 8) = xzr;
            } else {
                w5 = *(uint64_t*)0x6e5aa0;
                if (w5 != 0) {
                    sub_36bbc0(x0, x1, x2, x3, x4, *(void*)(x3 + 16));
                    *(void*)(x25) = x5;
                }
                *(void*)(x3 + 16) = xzr;
            }
        }
        x5 = *(void*)(x4 + 0x28);
    }
    x3 = *(void*)(x4);
    x27 = *(void*)(x3);
    w6 = *(uint64_t*)0x6e5aa0;
    if (w6 != 0) {
        sub_36bbd0(x0, x1, x2, x3, x4, x5, *(void*)(x3 + 0x140), *(void*)(x4 + 0x40));
        *(void*)(x25)[0] = x6; *(void*)(x25)[1] = x7;
    }
    *(void*)(x3 + 0x140) = xzr;
    *(void*)(x4 + 0x40) = xzr;
    w3 = *(uint64_t*)0x6e5aa0;
    if (w3 != 0) {
        sub_36bbc0(x0, x1, x2, *(void*)(x4 + 0x18));
        *(void*)(x25) = x3;
    }
    *(void*)(x4 + 0x18) = xzr;
    x3 = xzr;
    *(void*)(x4 + 0x20) = x3;
    w3 = *(uint64_t*)0x6e5aa0;
    if (w3 != 0) {
        x3 = *(void*)(x4 + 8)[0]; x6 = *(void*)(x4 + 8)[1];
        sub_36bbd0();
        *(void*)(x25)[0] = x3; *(void*)(x25)[1] = x6;
    }
    *(void*)(x4 + 8)[0] = xzr; *(void*)(x4 + 8)[1] = xzr;
    *(void*)(x4 + 0x38) = wzr;
    x0 = x4;
    x2 = x5;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_34ab18:
    x0 = xzr;
    x1 = xzr;
    x2 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    x5 = *(void*)(x4 + 16);
    if (x5 != 0) {
        if (x3 == 0) {
            goto label_34abfc;
        } else {
            goto label_34abd8;
        }
        goto label_34abb8;
    }
    goto label_34ac08;
}

