// sub_347780 at 0x347780, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_347780()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_34788c:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    x2 = *(uint64_t*)0x6e562c;
    x0 += 0x60;
    sub_366de0(x0, x2);
    x3 = *(uint64_t*)0x6e562c;
    x27 += 0x678;
    *(void*)(x27)[0] = x3; *(void*)(x27)[1] = x3;
    w3 = *(uint64_t*)0x6e5aa0;
    if (w3 != 0) {
        x0 = sub_36bbd0(x0, *(uint64_t*)0x6b9670);
        *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x1;
    }
    *(uint64_t*)0x6b9670 = x0;
    x0 = xzr;
    while (true) {
        x1 = *(uint64_t*)0x6e562c;
        if (w0 >= w1) {
            break;
        } else {
            stack_24 = w0;
            __asm("sxtw x1, w0");
            stack_28 = x1;
            x1 = *(uint64_t*)0x6b8b70;
            __asm("sxtw x2, w0");
            x0 = *(void*)(x1 + (x2 << 3));
            sub_3513d0(x0);
            x27 += 0x670;
            x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
            x3 = stack_28;
            if (x3 >= x2 /* unsigned */) {
                goto label_347884;
            } else {
                x1 += (x3 << 4);
                *(void*)(x1 + 8) = x0;
                w2 = *(uint64_t*)0x6e5aa0;
                if (w2 != 0) {
                    sub_36bbd0(x0, x1, *(void*)(x1));
                    x3 = stack_30;
                    *(void*)(x25)[0] = x3; *(void*)(x25)[1] = x2;
                } else {
                    x3 = stack_30;
                }
                *(void*)(x1) = x3;
                x1 = stack_24;
                x0 = x1 + 1;
                continue;
            }
        }
        break;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_347884:
    sub_36bea0();
    goto label_34788c;
}

