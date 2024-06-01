package com.xuecheng.base.valid.group;

import javax.validation.GroupSequence;

@GroupSequence(value = {
        SelectGroup.ValidateSequence.Validate1.class,
        SelectGroup.ValidateSequence.Validate2.class,
        SelectGroup.ValidateSequence.Validate3.class,
        SelectGroup.ValidateSequence.Validate4.class,
        SelectGroup.ValidateSequence.Default.class,})
public interface SelectGroup {
    /**
     * 校验顺序
     * <p>校验类别
     * </p>
     */
    interface ValidateSequence {
        interface Validate1 {
        }

        interface Validate2 {
        }

        interface Validate3 {
        }

        interface Validate4 {
        }

        interface Default {
        }
    }

    /**
     *<P>检验类别：
     * com.yq.luckdraw.controller.UserController#luckDraw(com.yq.luckdraw.pojo.User)
     * </P>
     */
    @GroupSequence(value = {
            infoValid1.Sequence.Validate1.class,
            infoValid1.Sequence.Validate2.class,
            infoValid1.Sequence.Validate3.class,
            infoValid1.Sequence.Validate4.class,
            infoValid1.Sequence.Default.class,
    })
    interface infoValid1 {
        interface Sequence {
            interface Validate1 {
            }

            interface Validate2 {
            }

            interface Validate3 {
            }

            interface Validate4 {
            }

            interface Default {
            }
        }
    }

    /**
     *<p>检验类别：
     *</p>
     */
    @GroupSequence(value = {
            infoValid2.Sequence.Validate1.class,
            infoValid2.Sequence.Validate2.class,
            infoValid2.Sequence.Validate3.class,
            infoValid2.Sequence.Validate4.class,
            infoValid2.Sequence.Default.class,
    })
    interface infoValid2 {
        interface Sequence {
            interface Validate1 {
            }

            interface Validate2 {
            }

            interface Validate3 {
            }

            interface Validate4 {
            }

            interface Default {
            }
        }
    }

    /**
     */
    @GroupSequence(value = {
            infoValid3.Sequence.Validate1.class,
            infoValid3.Sequence.Validate2.class,
            infoValid3.Sequence.Validate3.class,
            infoValid3.Sequence.Validate4.class,
            infoValid3.Sequence.Default.class,
    })
    interface infoValid3 {
        interface Sequence {
            interface Validate1 {
            }

            interface Validate2 {
            }

            interface Validate3 {
            }

            interface Validate4 {
            }

            interface Default {
            }
        }
    }

    /**
     *
     */
    @GroupSequence(value = {
            infoValid4.Sequence.Validate1.class,
            infoValid4.Sequence.Validate2.class,
            infoValid4.Sequence.Validate3.class,
            infoValid4.Sequence.Validate4.class,
            infoValid4.Sequence.Default.class,
    })
    interface infoValid4 {
        interface Sequence {
            interface Validate1 {
            }

            interface Validate2 {
            }

            interface Validate3 {
            }

            interface Validate4 {
            }

            interface Default {
            }
        }
    }
}
