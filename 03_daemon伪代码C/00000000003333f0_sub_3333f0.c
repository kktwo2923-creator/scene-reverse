// sub_3333f0 at 0x3333f0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3333f0()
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
    stack_48 = x0;
    x3 = *(void*)(x0 + 0x20)[0]; x4 = *(void*)(x0 + 0x20)[1];
    stack_28 = x4;
    stack_20 = x3;
    *(void*)(x0 + 1) = wzr;
    while (true) {
        x1 = *(void*)(x4);
        x0 = sub_362550(x4, x1, 1);
        if (((w0 >> 0) & 1) == 0) {
            x4 = stack_28;
            continue;
        } else {
            break;
        }
        break;
    }
    x0 = stack_30;
    if (x0 == 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x2 = stack_48;
        x1 = x0;
        while (true) {
            x3 = *(void*)(x2 + 8);
            *(void*)(x0 + 8) = x3;
            x3 = *(void*)(x2 + 16);
            *(void*)(x0 + 16) = x3;
            x3 = *(void*)(x0 + 0x20);
            if (x3 != 0) {
                x0 = x3;
                continue;
            } else {
                break;
            }
            break;
        }
        w3 = *(uint64_t*)0x6e6aa0;
        if (w3 != 0) {
            sub_36bbf0(x0, x1, x2, *(void*)(x0 + 0x20), *(void*)(x2 + 0x20));
            x5 = stack_20;
            *(void*)(x25)[0] = x5; *(void*)(x25)[1] = x3;
            *(void*)(x25 + 16)[0] = x1; *(void*)(x25 + 16)[1] = x4;
        } else {
            x5 = stack_20;
        }
        *(void*)(x0 + 0x20) = x5;
        *(void*)(x2 + 0x20) = x1;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

