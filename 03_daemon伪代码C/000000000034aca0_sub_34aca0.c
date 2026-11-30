// sub_34aca0 at 0x34aca0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34aca0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_34add0:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_34ad44:
    w0 = *(uint64_t*)0x6e5aa0;
    if (w0 != 0) {
        x0 = sub_36bbd0(*(void*)(x3 + 16));
        *(void*)(x25)[0] = x2; *(void*)(x25)[1] = x0;
    }
    *(void*)(x3 + 16) = x2;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    x2 = *(void*)(x1 + 8);
    x3 = *(void*)(x1 + 0x40);
    x4 = *(void*)(x2 + 16);
    w5 = *(uint64_t*)0x6e5aa0;
    if (w5 != 0) {
        sub_36bc10(x0, x1, x2, x3, x4, *(void*)(x2 + 16), *(void*)(x1 + 0x40), *(void*)(x1 + 8));
        *(void*)(x25)[0] = x1; *(void*)(x25)[1] = x5;
        *(void*)(x25 + 16)[0] = x2; *(void*)(x25 + 16)[1] = x6;
        *(void*)(x25 + 0x20)[0] = x4; *(void*)(x25 + 0x20)[1] = x7;
    }
    *(void*)(x2 + 16) = x1;
    *(void*)(x1 + 0x40) = x2;
    *(void*)(x1 + 8) = x4;
    if (x4 != 0) {
        w5 = *(uint64_t*)0x6e5aa0;
        if (w5 != 0) {
            sub_36bbd0(x0, x1, x2, x3, x4, *(void*)(x4 + 0x40));
            *(void*)(x25)[0] = x1; *(void*)(x25)[1] = x5;
        }
        *(void*)(x4 + 0x40) = x1;
    }
    w4 = *(uint64_t*)0x6e5aa0;
    if (w4 != 0) {
        sub_36bbd0(x0, x1, x2, x3, *(void*)(x2 + 0x40));
        *(void*)(x25)[0] = x3; *(void*)(x25)[1] = x4;
    }
    *(void*)(x2 + 0x40) = x3;
    if (x3 == 0) {
        x27 = *(void*)(x0);
        w1 = *(uint64_t*)0x6e5aa0;
        if (w1 != 0) {
            sub_36bbd0(x0, *(void*)(x0 + 8));
            *(void*)(x25)[0] = x2; *(void*)(x25)[1] = x1;
        }
        *(void*)(x0 + 8) = x2;
    } else {
        x4 = *(void*)(x3 + 16);
        if (x1 != x4) {
            x4 = *(void*)(x3 + 8);
            if (x1 != x4) {
                sub_365130("semaRoot rotateLeftbad notifyList sizeruntime: preempt g0bad file descriptortoo many open filesdirectory not emptydevice...", 0x13);
                goto label_34add0;
            } else {
                w0 = *(uint64_t*)0x6e5aa0;
                if (w0 != 0) {
                    x0 = sub_36bbd0(*(void*)(x3 + 8));
                    *(void*)(x25)[0] = x2; *(void*)(x25)[1] = x0;
                }
                *(void*)(x3 + 8) = x2;
            }
        } else {
            goto label_34ad44;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

