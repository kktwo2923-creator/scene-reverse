// sub_3579d0 at 0x3579d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3579d0()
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
    x2 += 0x61c;
    w2 = *(uint64_t*)0x6e561c;
    if (w2 != 0) {
label_357a08:
        x1 += 0xfc8;
    } else {
        x2 = *(void*)(x28 + 0x30);
        x2 = *(void*)(x2 + 0xb8);
        if (x28 == x2) {
            x1 += 0xfe8;
        } else {
            goto label_357a08;
        }
    }
    x3 = *(uint64_t*)0x6a5a00;
    x26 = x1;
    (*x2)(x3, x0, *(void*)(x1));
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

