// sub_357050 at 0x357050, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_357050()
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
    stack_20 = x30;
    stack_8 = x29;
    w2 = *(void*)(x0 + 0x59);
    if (((w2 >> 2) & 1) != 0) {
        x0 = *(void*)(x0 + 16);
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_28 = x0;
        x2 = *(void*)(x0)[0]; x0 = *(void*)(x0)[1];
        w3 = *(void*)(x2);
        x2 = *(void*)(x2 + 4);
        x4 = 0x7cd0b7fd;
        w2 *= w4;
        x0 = sub_351f50(x0, x3 ^ x2);
        x2 = stack_28;
        x3 = *(void*)(x2 + 16);
        if (x0 < x3 /* unsigned */) {
            x0 = x3 - 1;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x0 = x2;
            x0 = *(void*)(x0 + 16);
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
}

