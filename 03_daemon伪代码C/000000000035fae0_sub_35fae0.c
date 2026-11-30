// sub_35fae0 at 0x35fae0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35fae0()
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
    stack_60 = x30;
    stack_8 = x29;
    x1 = *(void*)(x0 + 0x528);
    if (x1 == 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_68 = x0;
        x0 += 0xff8;
        sub_30b8d0();
        x27 += 0xfe0;
        x0 = *(void*)(x27)[0]; x1 = *(void*)(x27)[1];
        x2 = *(uint64_t*)0x6b9ff0;
        x1 += 1;
        x3 = stack_68;
        x3 = *(void*)(x3 + 0x528);
        if (x2 < x1 /* unsigned */) {
            stack_50 = x3;
            x4 += 0x320;
            sub_366eb0(x0, x1, x2, 1);
            *(uint64_t*)0x6b9ff0 = x2;
            w5 = *(uint64_t*)0x6e5aa0;
            if (w5 != 0) {
                x0 = sub_36bbd0(x0, x1, *(uint64_t*)0x6b9fe0);
                *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x2;
            }
            *(uint64_t*)0x6b9fe0 = x0;
            x3 = stack_50;
        }
        *(uint64_t*)0x6b9fe8 = x1;
        x1 -= 1;
        x0 += 0xff8;
        sub_30bda0(x0, x1, x2, x3);
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

