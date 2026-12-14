// memcpy_s @ 140033774

/* Library Function - Single Match
    memcpy_s
   
   Libraries: Visual Studio 2015, Visual Studio 2017, Visual Studio 2019 */

errno_t __cdecl memcpy_s(void *_Dst,rsize_t _DstSize,void *_Src,rsize_t _MaxCount)

{
  ulong *puVar1;
  ulong uVar2;
  
  if (_MaxCount == 0) {
LAB_140033791:
    uVar2 = 0;
  }
  else {
    if (_Dst == (void *)0x0) {
LAB_14003379a:
      puVar1 = __doserrno();
      uVar2 = 0x16;
    }
    else {
      if ((_Src != (void *)0x0) && (_MaxCount <= _DstSize)) {
        FUN_140027850(_Dst,_Src,_MaxCount);
        goto LAB_140033791;
      }
      FUN_140028d10(_Dst,0,_DstSize);
      if (_Src == (void *)0x0) goto LAB_14003379a;
      if (_MaxCount <= _DstSize) {
        return 0x16;
      }
      puVar1 = __doserrno();
      uVar2 = 0x22;
    }
    *puVar1 = uVar2;
    FUN_14002d030();
  }
  return uVar2;
}

