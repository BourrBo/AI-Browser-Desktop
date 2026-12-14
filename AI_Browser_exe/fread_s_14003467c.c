// fread_s @ 14003467c

/* Library Function - Single Match
    fread_s
   
   Libraries: Visual Studio 2017 Release, Visual Studio 2019 Release */

size_t __cdecl fread_s(void *_DstBuf,size_t _DstSize,size_t _ElementSize,size_t _Count,FILE *_File)

{
  ulong *puVar1;
  ulonglong uVar2;
  
  if ((_ElementSize != 0) && (_Count != 0)) {
    if (_File != (FILE *)0x0) {
      FUN_1400339e4((longlong)_File);
      uVar2 = FUN_1400343fc(_DstBuf,_DstSize,_ElementSize,_Count,_File);
      FUN_1400339f0((longlong)_File);
      return uVar2;
    }
    if (_DstSize != 0xffffffffffffffff) {
      FUN_140028d10(_DstBuf,0,_DstSize);
    }
    puVar1 = __doserrno();
    *puVar1 = 0x16;
    FUN_14002d030();
  }
  return 0;
}

