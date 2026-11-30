// sub_305670 at 0x305670, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_305670()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(w0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    if (w0 <= 0) {
        sub_332270();
    }
    w4 = *(uint64_t*)0x6e55ae;
    if (((w4 >> 0) & 1) == 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x27 += 0xb10;
        x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
        sub_3056f0(x0, x1, x2, *(uint64_t*)0x6e5b20);
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

