// seekoff @ 140011f14

/* Library Function - Single Match
    protected: virtual class std::fpos<struct _Mbstatet> __cdecl std::basic_filebuf<char,struct
   std::char_traits<char> >::seekoff(__int64,int,int) __ptr64
   
   Libraries: Visual Studio 2017 Release, Visual Studio 2019 Release */

__int64 __thiscall
std::basic_filebuf<char,std::char_traits<char>_>::seekoff
          (basic_filebuf<char,std::char_traits<char>_> *this,__int64 param_1,int param_2,int param_3
          )

{
  longlong lVar1;
  bool bVar2;
  int iVar3;
  undefined8 uVar4;
  LARGE_INTEGER LVar5;
  undefined4 in_register_00000084;
  fpos_t local_res8;
  
  LVar5.s.HighPart = in_register_00000084;
  LVar5.s.LowPart = param_2;
  if ((((basic_filebuf<char,std::char_traits<char>_> *)**(longlong **)(this + 0x38) == this + 0x70)
      && (param_3 == 1)) && (*(longlong *)(this + 0x68) == 0)) {
    LVar5.QuadPart = LVar5.QuadPart + -1;
  }
  if (*(longlong *)(this + 0x80) != 0) {
    bVar2 = FUN_14000a850((longlong *)this);
    if (bVar2) {
      if ((LVar5.QuadPart != 0) || (param_3 != 1)) {
        iVar3 = FUN_1400349cc(*(FILE **)(this + 0x80),LVar5,param_3);
        if (iVar3 != 0) goto LAB_140011fd3;
      }
      iVar3 = fgetpos(*(FILE **)(this + 0x80),&local_res8);
      if (iVar3 == 0) {
        if ((basic_filebuf<char,std::char_traits<char>_> *)**(longlong **)(this + 0x18) ==
            this + 0x70) {
          lVar1 = *(longlong *)(this + 0x88);
          uVar4 = *(undefined8 *)(this + 0x90);
          **(longlong **)(this + 0x18) = lVar1;
          **(longlong **)(this + 0x38) = lVar1;
          **(int **)(this + 0x50) = (int)uVar4 - (int)lVar1;
        }
        uVar4 = *(undefined8 *)(this + 0x74);
        *(undefined8 *)(param_1 + 8) = 0;
        *(fpos_t *)param_1 = local_res8;
        goto LAB_140011fde;
      }
    }
  }
LAB_140011fd3:
  *(undefined8 *)param_1 = 0xffffffffffffffff;
  *(undefined8 *)(param_1 + 8) = 0;
  uVar4 = 0;
LAB_140011fde:
  *(undefined8 *)(param_1 + 0x10) = uVar4;
  return param_1;
}

