// sub_318730 at 0x318730, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_318730()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369af0(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_40 = x30;
    stack_8 = x29;
    x2 = *(void*)(x26 + 0x20)[0]; x3 = *(void*)(x26 + 0x20)[1];
    x5 = *(void*)(x26 + 8)[0]; x0 = *(void*)(x26 + 8)[1];
    *(uint64_t*)0x6bbae1 = wzr;
    w6 = *(uint64_t*)0x6bbae2;
    *(uint64_t*)0x6bbae2 = wzr;
    sub_339e20(x0, *(void*)(x26 + 0x18), x2, x3, *(void*)(x26 + 0x30), x5, w6);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

