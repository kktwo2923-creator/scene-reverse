// sub_330920 at 0x330920, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
void sub_330920(int64_t x2)
{
    if (((w2 >> 0) & 1) == 0) {
        x4 = xzr;
        x3 = xzr;
        x2 = xzr;
        x5 = xzr;
    } else {
        x2 += 0xa20;
        x2 = *(uint64_t*)0x6e6a20;
        x3 += 0xa28;
        x3 = *(uint64_t*)0x6e6a28;
        x4 += 0xa30;
        x4 = *(uint64_t*)0x6e6a30;
        x5 += 0xa38;
        x5 = *(uint64_t*)0x6e6a38;
    }
    x6 = x3 + x4;
    x3 = x2 + x3;
    x3 = x4 + x3;
    x3 = x5 + x3;
    x4 += 0xc30;
    x4 = *(uint64_t*)0x6e5c30;
    x7 += 0xc38;
    x7 = *(uint64_t*)0x6e5c38;
    x8 = *(void*)(x0);
    x2 = x8 + x2;
    *(void*)(x0) = x2;
    x2 = *(void*)(x0 + 8);
    x2 += x6;
    *(void*)(x0 + 8) = x2;
    x2 = *(void*)(x0 + 16);
    x2 += x5;
    *(void*)(x0 + 16) = x2;
    x2 = *(void*)(x0 + 0x20);
    x2 = x3 + x2;
    *(void*)(x0 + 0x20) = x2;
    x2 = *(void*)(x0 + 0x28);
    x2 += x4;
    *(void*)(x0 + 0x28) = x2;
    x2 = *(void*)(x0 + 0x30);
    x2 += x7;
    *(void*)(x0 + 0x30) = x2;
    x2 = *(void*)(x0 + 0x38);
    x3 = x4 + x7;
    x2 = x3 + x2;
    *(void*)(x0 + 0x38) = x2;
    x27 += 0x6c8;
    x2 = *(void*)(x27)[0]; x3 = *(void*)(x27)[1];
    x1 -= x2;
    x2 = *(uint64_t*)0x6e5630;
    x1 = x2 * x1;
    *(void*)(x0 + 0x50) = x1;
    x1 += 0xbf8;
    x1 = *(uint64_t*)0x6bdbf8;
    x2 = *(void*)(x0 + 0x40);
    x1 = x2 + x1;
    *(void*)(x0 + 0x40) = x1;
    x2 = *(void*)(x0 + 0x50);
    x3 = *(void*)(x0 + 0x20);
    x4 = *(void*)(x0 + 0x38);
    x3 += x4;
    x1 = x3 + x1;
    x1 = x2 - x1;
    *(void*)(x0 + 0x48) = x1;
    return;
}

