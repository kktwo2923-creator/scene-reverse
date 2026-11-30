// sub_347490 at 0x347490, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_347490()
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
    stack_40 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    x1 = x0 + 16;
    x2 = *(void*)(x1);
    if (x2 == 0) {
        x2 += 0xb68;
        x2 = *(uint64_t*)0x6b9b68;
        if (x2 == 0) {
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            stack_48 = x0;
            x0 += 0x920;
            x0 = sub_30e0a0(x0, x1, x2);
            stack_20 = x0;
            x1 = stack_28;
            x26 = *(void*)(x1);
            x1 = *(void*)(x26);
            x2 = stack_48;
            x0 = *(void*)(x2)[0]; x2 = *(void*)(x2)[1];
            (*x3)(x0, x2, x2, x1);
            w1 = *(uint64_t*)0x6e6aa0;
            if (w1 != 0) {
                x2 = stack_20;
                x0 = sub_36bbd0(x0, x1, x2, *(void*)(x2));
                *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x3;
            } else {
                x2 = stack_20;
            }
            *(void*)(x2) = x0;
            x0 = sub_362550(stack_30, xzr);
            if (((w0 >> 0) & 1) == 0) {
                x1 = stack_30;
                x0 = *(void*)(x1);
            } else {
                x0 = stack_20;
            }
label_34756c:
            x26 = *(void*)(x0);
            (*x0)(*(void*)(x26));
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    } else {
        x0 = x2;
        goto label_34756c;
    }
}

